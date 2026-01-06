package com.github.skyblue.FlashCards.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class FlashCard {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  private String question;
  private String answer;

  @ManyToOne(fetch = FetchType.LAZY)
  private LearningStack learningStack;
}
