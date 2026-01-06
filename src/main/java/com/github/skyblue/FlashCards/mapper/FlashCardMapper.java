package com.github.skyblue.FlashCards.mapper;

import com.github.skyblue.FlashCards.controller.dtos.FlashCardDto;
import com.github.skyblue.FlashCards.controller.dtos.FlashCardRequest;
import com.github.skyblue.FlashCards.entity.FlashCard;
import com.github.skyblue.FlashCards.service.bos.FlashCardBO;

public final class FlashCardMapper {
  public static FlashCardBO toBO(FlashCard flashCard) {
    return new FlashCardBO(flashCard.getId(), flashCard.getQuestion(), flashCard.getAnswer());
  }

  public static FlashCard toEntity(FlashCardBO flashCardBO) {
    FlashCard flashCard = new FlashCard();
    flashCard.setQuestion(flashCardBO.question());
    flashCard.setAnswer(flashCardBO.answer());
    return flashCard;
  }

  public static FlashCardDto toDto(FlashCardBO flashCardBO) {
    return new FlashCardDto(
        flashCardBO.id(), flashCardBO.question(), flashCardBO.answer());
  }

  public static FlashCardBO toBO(FlashCardRequest flashCardRequest) {
    return new FlashCardBO(0, flashCardRequest.question(), flashCardRequest.answer());
  }
}
