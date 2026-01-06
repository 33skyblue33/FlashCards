package com.github.skyblue.FlashCards.mapper;

import com.github.skyblue.FlashCards.controller.dtos.UserDto;
import com.github.skyblue.FlashCards.controller.dtos.UserRequest;
import com.github.skyblue.FlashCards.entity.User;
import com.github.skyblue.FlashCards.service.bos.LearningStackBO;
import com.github.skyblue.FlashCards.service.bos.UserBO;
import java.util.ArrayList;

public final class UserMapper {
  public static UserBO toBO(User user) {
    return new UserBO(
        user.getId(),
        user.getUsername(),
        user.getStacks().stream().map(LearningStackMapper::toBO).toList());
  }

  public static User toEntity(UserBO userBO) {
    User user = new User();
    user.setUsername(userBO.username());
    return user;
  }

  public static UserDto toDto(UserBO userBO) {
    return new UserDto(userBO.id(), userBO.username());
  }

  public static UserBO toBO(UserRequest userRequest) {
    return new UserBO(0, userRequest.username(), new ArrayList<LearningStackBO>());
  }
}
