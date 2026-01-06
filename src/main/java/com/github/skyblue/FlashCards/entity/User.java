package com.github.skyblue.FlashCards.entity;

import jakarta.persistence.*;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  private String username;

  @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<LearningStack> stacks;
}
