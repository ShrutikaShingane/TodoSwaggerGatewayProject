package com.example.notification;
import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/notifications") public class NotificationController {
 @PostMapping("/todo-created") public ResponseEntity<String> created(@RequestBody NotificationRequest r) {
 String email=(r.getEmail()==null||r.getEmail().trim().isEmpty())?"student@example.com":r.getEmail();
 System.out.println("[MOCK EMAIL] To: "+email+" | Todo created: #"+r.getTodoId()+" - "+r.getTitle());
 return ResponseEntity.ok("Mock email notification logged.");
 }}