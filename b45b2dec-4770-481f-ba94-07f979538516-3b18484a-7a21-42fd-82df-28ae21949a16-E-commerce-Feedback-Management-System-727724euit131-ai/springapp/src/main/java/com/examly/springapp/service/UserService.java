package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService {
    @Autowired
    UserRepo repo;
    public User addUser(User user){
        repo.save(user);
        return user;

    }
    public List<User> getAlluser(){
        return repo.findAll();
    }
    public User getuserById(int userId){
        return repo.findById(userId).get();
    }
    public User updateuserById(int userId,User user){
        user.setId(userId);
        return repo.save(user);
    }
    public List<User> getuserbyrole(String role){
        return repo.getUsersByRole(role);
    }
    public List<User> getusersByUsernameAndRole(String username,String  role){
        return repo.getUsersByUsernameAndRole(username, role);

    }

}
