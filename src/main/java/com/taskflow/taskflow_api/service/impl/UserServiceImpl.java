package com.taskflow.taskflow_api.service.impl;

import com.taskflow.taskflow_api.dto.request.ChangePasswordRequest;
import com.taskflow.taskflow_api.dto.request.LoginRequest;
import com.taskflow.taskflow_api.dto.request.RegisterRequest;
import com.taskflow.taskflow_api.dto.request.UpdateProfileRequest;
import com.taskflow.taskflow_api.dto.response.AuthResponse;
import com.taskflow.taskflow_api.dto.response.UserResponse;
import com.taskflow.taskflow_api.entity.User;
import com.taskflow.taskflow_api.entity.UserRole;
import com.taskflow.taskflow_api.exception.BadCredentialsException;
import com.taskflow.taskflow_api.exception.EmailAlreadyUsedException;
import com.taskflow.taskflow_api.exception.ResourceNotFoundException;
import com.taskflow.taskflow_api.mapper.UserMapper;
import com.taskflow.taskflow_api.repository.UserRepository;
import com.taskflow.taskflow_api.service.UserService;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    //Inscription
    @Override
    public UserResponse register(RegisterRequest req) {
        if(userRepository.existsByEmail(req.email())){
            throw new EmailAlreadyUsedException("Email already exist : "+req.email());
        }
        User user=User.builder()
                .email(req.email())
                .password(req.password())
                .firstName(req.firstName())
                .lastName(req.lastName())
                .role(UserRole.MEMBER)
                .active(true)
                .build();
        return userMapper.toResponse(userRepository.save(user));
    }

    //Connexion
    @Override
    public AuthResponse login(LoginRequest req) {
        User user=userRepository.findByEmail(req.email()).orElseThrow(()->new BadCredentialsException("Email ou mot de passe incorrect"));
        if(!user.getPassword().equals(req.password())){
            throw new BadCredentialsException("Email ou mot de passe incorrect");
        }
        if(!Boolean.TRUE.equals(user.getActive())){
            throw new BadCredentialsException("Compte désactivé");
        }
        return new AuthResponse("Connexion réussi avec sucess",userMapper.toResponse(user));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getById(Long id) {
        return null;
    }

    @Override
    @Transactional(readOnly=true)
    public UserResponse getByEmail(String email) {
        User user=userRepository.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("utilisateur","email",email));
        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse updateProfile(Long id,UpdateProfileRequest req) {
        User user=findOrThrow(id);
        user.setFirstName(req.firstName());
        user.setLastName(req.lastName());
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public void changePassword(Long id, ChangePasswordRequest req) {
        User user=findOrThrow(id);
        //Todo:password.matches
        if(!user.getPassword().equals(req.oldPassword())){
            throw new BadCredentialsException("Ancien mot de passe incorrect");
        }
        user.setPassword(req.newPassword());
        userRepository.save(user);
    }

    @Override
    public void deactive(Long id) {
        User user=findOrThrow(id);
        user.setActive(false);
        userRepository.save(user);
    }

    //trouver user
    private User findOrThrow(Long id){
        return userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("utilisateur","id",id));
    }
}
