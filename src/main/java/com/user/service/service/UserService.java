package com.user.service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.service.model.User;
import com.user.service.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public User createUser(User user) {
		return userRepository.save(user);
	}
	
	public User updateUser(Integer id, User userObj) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
        	user.setFirstName(userObj.getFirstName());
        	user.setLastName(userObj.getLastName());
        	user.setEmail(userObj.getEmail());
        	user.setPassword(userObj.getPassword());
            return userRepository.save(user);
        }
        return null;
    }

    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

}
