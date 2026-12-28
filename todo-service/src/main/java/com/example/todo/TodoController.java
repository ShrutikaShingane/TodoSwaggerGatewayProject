package com.example.todo;
import java.util.*; import java.util.concurrent.atomic.AtomicLong; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/todos") public class TodoController {
 private final Map<Long,Todo> data=new LinkedHashMap<Long,Todo>(); private final AtomicLong ids=new AtomicLong(); private final NotificationClient client;
 public TodoController(NotificationClient client){this.client=client;}
 @GetMapping public Collection<Todo> all(){return data.values();}
 @PostMapping public ResponseEntity<Todo> create(@RequestBody Todo request){
 if(request.getTitle()==null||request.getTitle().trim().isEmpty())return ResponseEntity.badRequest().build();
 Todo saved=new Todo(ids.incrementAndGet(),request.getTitle().trim()); data.put(saved.getId(),saved);
 try{client.send(new NotificationRequest(saved.getId(),saved.getTitle(),"student@example.com"));}catch(Exception e){System.err.println("Todo saved, notification failed: "+e.getMessage());}
 return ResponseEntity.status(201).body(saved);
 }}