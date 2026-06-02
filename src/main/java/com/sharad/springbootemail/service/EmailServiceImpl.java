package com.sharad.springbootemail.service;

import com.sharad.springbootemail.entity.Customer;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;


@Service
@Slf4j
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    private TemplateEngine templateEngine;     // send thymleaf page
    @Override
    public void sendAccountCreationEmail(Customer customer) {
        log.info("Creating Thymeleaf context");
       Context context = new Context();
       log.info("setting variable to context...");
       context.setVariable("customerName", customer.getName());
       context.setVariable("accountType", customer.getAccountType());
       context.setVariable("branchName", customer.getBranchName());
       context.setVariable("accountNumber", customer.getAccountNumber());

       log.info("processing the template ");
       String html=templateEngine.process("email/account-created",context);

       // mail logic
        log.info("creating mimeMessage and helper ");
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(
                    mimeMessage,
                    true,
                    "UTF-8");
            helper.setTo(customer.getEmail());
            helper.setSubject("Account Created Successfully !");
            helper.setText(html,true);
            // adding logo and pdf
            addLogo(helper);
            addAttachment(helper);

            log.info("sending email ....");
            mailSender.send(mimeMessage);

        } catch (MessagingException e) {
            log.error("Getting error : "+e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // inline image
    public  void addLogo(MimeMessageHelper helper)
                throws MessagingException {
        ClassPathResource resource = new ClassPathResource("static/logo.png");
        helper.addInline("logo", resource);
    }

    public void addAttachment(MimeMessageHelper helper)
            throws MessagingException {
        ClassPathResource resource = new ClassPathResource("files/details.pdf");
        helper.addAttachment("details.pdf", resource);
        System.out.println(resource.exists());
    }
}
