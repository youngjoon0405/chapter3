package chapter4.user.service;


import chapter4.user.dto.*;
import chapter4.user.dto.*;
import chapter4.user.entity.User;
import chapter4.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    //저장
    @Transactional
    public CreateUserResponse save(@RequestBody CreateUserRequest request) {
        User user = new User(
                request.getName(),
                request.getEmail()
        );
        User savedUser = userRepository.save(user);

        return new CreateUserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getModifiedAt(),
                savedUser.getCreatedAt()
        );
    }
   // 단 건 조회
    @Transactional(readOnly = true)
    public GetOneUserResponse getOne(Long userId) {
       User user = userRepository.findById(userId).orElseThrow(
               () ->new IllegalStateException("없는 유저 입니다.")
       );
       return  new GetOneUserResponse(
               user.getId(),
               user.getName(),
               user.getEmail(),
               user.getCreatedAt(),
               user.getModifiedAt()
       );
    }

    // 다 건 조회
    @Transactional(readOnly = true)
    public List<GetOneUserResponse> getAll() {
      List<User> users =  userRepository.findAll();

      List<GetOneUserResponse> dtos = new ArrayList<>();

        for (User user : users) {
           GetOneUserResponse dto = new GetOneUserResponse(
                   user.getId(),
                   user.getName(),
                   user.getEmail(),
                   user.getCreatedAt(),
                   user.getModifiedAt()
           );
           dtos.add(dto);
        }
        return dtos;
    }
   //업데이트
    @Transactional
    public UpdateUserResponse update(Long userId, UpdateUserRequest request) {
        User user = userRepository.findById(userId).orElseThrow(
                () ->new IllegalStateException("없는 유저 입니다.")
        );
        user.update(
                request.getName(),
                request.getEmail()

        );
        return new UpdateUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    @Transactional
    public void delete(Long userId) {

        Boolean existence = userRepository.existsById(userId);

        if(!existence) {
            throw new IllegalStateException("없는 유저 입니다.");
        }

        userRepository.deleteById(userId);

    }






}
