package com.github.skyblue.FlashCards.entity;

import jakarta.persistence.*;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class LearningStack {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  private String name;
  private String description;

  @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<FlashCard> flashCards;

  @ManyToOne(fetch = FetchType.LAZY)
  private User user;
}
