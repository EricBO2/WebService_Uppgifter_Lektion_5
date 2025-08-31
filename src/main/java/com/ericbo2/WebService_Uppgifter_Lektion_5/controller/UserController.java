package com.ericbo2.WebService_Uppgifter_Lektion_5.controller;


import com.ericbo2.WebService_Uppgifter_Lektion_5.model.CustomUser;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    List<CustomUser> users = new ArrayList<CustomUser>(
            List.of(
                    new CustomUser(1,"Eric","123",true),
                    new CustomUser(2,"Alva","961",false),
                    new CustomUser(4,"Marie","456",true),
                    new CustomUser(5,"Michael","654",true)
            )
    );
    @GetMapping("/")
    public ResponseEntity<List<CustomUser>> getAllUsers() {
        return ResponseEntity.ok(users);
    }

    @GetMapping("/delete{username}")
    public ResponseEntity<String> deleteUser(@PathVariable String username) {
        for (CustomUser user : users) {
            if(username.equals(user.username())){
                users.remove(user);
                return ResponseEntity.ok("User "+user.username()+" successfully deleted");
            }
        }
        return ResponseEntity.status(404).body("User "+username+" not found");


    }


}
