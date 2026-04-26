package com.project.smartbudget.service;

import com.project.smartbudget.dto.UserDto;
import com.project.smartbudget.dto.UserResponseDto;
import com.project.smartbudget.entities.User;
import com.project.smartbudget.exception.UserNotFoundException;
import com.project.smartbudget.mapper.UserMapper;
import com.project.smartbudget.mapper.UserMapperManuel;
import com.project.smartbudget.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    PasswordEncoder passwordEncoder;

//    public List<UserResponseDto> getUsers(){
//
//        List<User> users =  userRepository.findAll();
//        return users.stream()
//                .map(UserMapperManuel::toDto)
//                .toList();
//    }
    public List<UserResponseDto> getUsers(){

            List<User> users =  userRepository.findAll();
            return users.stream()
                    .map(userMapper::toDto)
                    .toList();
        }


//    public UserResponseDto createUserMapperMauel(UserDto dto){
//
//        User user = UserMapperManuel.toEntity(dto);
//         userRepository.save(user);
//
//        return UserMapperManuel.toDto(user);
//    }

    public UserResponseDto createUser(UserDto dto){

        User user = userMapper.toEntity(dto);
        String pw = user.getPassword();;
        user.setPassword(passwordEncoder.encode(pw));
        userRepository.save(user);

        return userMapper.toDto(user);
    }

    public void deleteUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        userRepository.delete(user);
    }

    public UserResponseDto updateUser(Long id, UserDto newUser){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("user not found"));

        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());
        user.setPassword(newUser.getPassword());

         userRepository.save(user);

        return UserMapperManuel.toDto(user);
    }

//    public UserResponseDto updateUserPartiel(Long id, UserDto dto){
//        User user = userRepository.findById(id).orElseThrow(
//                () -> new RuntimeException("User not found")
//        );
//        if(dto.getEmail() != null){
//            user.setEmail(dto.getEmail());
//        }
//        if(dto.getName() != null){
//            user.setEmail(dto.getEmail());
//        }
//        if(dto.getPassword() != null){
//            user.setPassword(dto.getPassword());
//        }
//        userRepository.save(user);
//        return UserMapperManuel.toDto(user);
//    }

    public UserResponseDto patchUser(Long id, UserDto dto){

        User user = userRepository.findById(id)
                    .orElseThrow(() -> new UserNotFoundException("user not found"));

            // 🔥 magie MapStruct
            userMapper.updateUserFromDto(dto, user);

            user = userRepository.save(user);

            return userMapper.toDto(user);
        }


}
