package com.email.emailwritersb;


import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins = {
        "https://manish1921131.github.io"  // Your GitHub Pages

})
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest) {
        String Response = emailService.generateEmailReply(emailRequest);
        return ResponseEntity.ok(Response);
    }
}
