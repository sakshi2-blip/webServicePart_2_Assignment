package com.webServicePart2.webServicePart2;


import com.webServicePart2.webServicePart2.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private static List<User> users = new ArrayList<>();
    private static int  count = 0;
    public User add(User user){
        user.setId(++count);
        users.add(user);
        return user;
    }
    public List<User> findAll(){
        return users;
    }

}
