package org.example.boot.service;

import org.example.boot.entity.User;
import org.example.boot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public List<User> getUserList(){
        return userRepository.findAll();
    }

    @Transactional
    public User findById(int id) throws Exception {
        return userRepository.findById(id).orElseThrow(()-> new Exception("oi"));
    }

    @Transactional
    public void save(User user){
        userRepository.save(user);
    }

    @Transactional
    public void updateUser(Integer id, User user) throws Exception {
        userRepository.update(id, user);
    }

    public void deleteUser(int id){
        userRepository.deleteById(id);
    }


}
