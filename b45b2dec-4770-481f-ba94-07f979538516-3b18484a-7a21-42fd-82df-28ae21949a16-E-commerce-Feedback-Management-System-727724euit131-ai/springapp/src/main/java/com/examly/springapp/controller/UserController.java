package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService service;
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user){
        try{
           User u=service.addUser(user);
           return ResponseEntity.status(HttpStatus.CREATED).body(u);

        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        }
@GetMapping
public ResponseEntity<List<User>> getAlluser(){
   try{
      List<User> u=service.getAlluser();
      return ResponseEntity.status(HttpStatus.OK).body(u);
   }
   catch(Exception obj){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
   }
}
@GetMapping("/{userId}")
public ResponseEntity<User> getProductctById(@PathVariable int userId){
   try{
      User u= service.getuserById(userId);
      return ResponseEntity.status(HttpStatus.OK).body(u);
   }
   catch(Exception obj){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
   }

}
@PutMapping("/{userId}")
public ResponseEntity<User> updateProduct(@PathVariable int userId,@RequestBody User user){
   try{
      User u=service.updateuserById(userId, user);
      return ResponseEntity.status(HttpStatus.OK).body(u);
   }
   catch(Exception obj){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
   }
}
// @GetMapping("/role/{role}")
// public ResponseEntity<List<User>> getuserByrole(@PathVariable String role){
//    try{
//       List<User> u=service.getuserbyrole(role);
//       return ResponseEntity.status(HttpStatus.OK).body(u);
//    }
//    catch(Exception obj){
//       return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//    }
//    }

   @GetMapping("/username/{username}/role/{role}")
   public ResponseEntity<List<User>> getusetByUsernameandRole(@PathVariable String username,@PathVariable String role ){
try{
   List<User> u=service.getusersByUsernameAndRole(username, role);
   return ResponseEntity.status(HttpStatus.OK).body(u);
}
catch(Exception obj){
   return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
}

}
@GetMapping("/role/{role}")
public ResponseEntity<?> getuserByrole(@PathVariable String role) {

    List<User> users = service.getuserbyrole(role);

    if (users == null || users.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No users found with role: " + role);
    }

    return ResponseEntity.ok(users);
}

   }
   


