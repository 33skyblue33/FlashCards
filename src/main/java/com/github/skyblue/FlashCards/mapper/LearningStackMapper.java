package com.github.skyblue.FlashCards.mapper;

import com.github.skyblue.FlashCards.controller.dtos.LearningStackDto;
import com.github.skyblue.FlashCards.controller.dtos.LearningStackRequest;
import com.github.skyblue.FlashCards.entity.LearningStack;
import com.github.skyblue.FlashCards.service.bos.FlashCardBO;
import com.github.skyblue.FlashCards.service.bos.LearningStackBO;
import java.util.ArrayList;

public final class LearningStackMapper {
  public static LearningStackBO toBO(LearningStack learningStack) {
    return new LearningStackBO(
        learningStack.getId(),
        learningStack.getName(),
        learningStack.getDescription(),
        learningStack.getFlashCards().stream().map(FlashCardMapper::toBO).toList());
  }

  public static LearningStack toEntity(LearningStackBO learningStackBO) {
    LearningStack learningStack = new LearningStack();
    learningStack.setName(learningStackBO.name());
    learningStack.setDescription(learningStackBO.description());
    return learningStack;
  }

  public static LearningStackDto toDto(LearningStackBO learningStackBO) {
    return new LearningStackDto(
        learningStackBO.id(), learningStackBO.name(), learningStackBO.description());
  }

  public static LearningStackBO toBO(LearningStackRequest learningStackRequest) {
    return new LearningStackBO(
        0,
        learningStackRequest.name(),
        learningStackRequest.description(),
        new ArrayList<FlashCardBO>());
  }
}
