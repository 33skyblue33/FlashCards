package com.github.skyblue.FlashCards.controller;

import com.github.skyblue.FlashCards.controller.dtos.FlashCardDto;
import com.github.skyblue.FlashCards.controller.dtos.FlashCardRequest;
import com.github.skyblue.FlashCards.controller.dtos.LearningStackDto;
import com.github.skyblue.FlashCards.controller.dtos.LearningStackRequest;
import com.github.skyblue.FlashCards.controller.dtos.UserDto;
import com.github.skyblue.FlashCards.controller.dtos.UserRequest;
import com.github.skyblue.FlashCards.mapper.FlashCardMapper;
import com.github.skyblue.FlashCards.mapper.LearningStackMapper;
import com.github.skyblue.FlashCards.mapper.UserMapper;
import com.github.skyblue.FlashCards.service.UserService;
import com.github.skyblue.FlashCards.service.bos.FlashCardBO;
import com.github.skyblue.FlashCards.service.bos.LearningStackBO;
import com.github.skyblue.FlashCards.service.bos.UserBO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
  private final UserService userService;

  @Autowired
  public UserController(UserService userService) {
    this.userService = userService;
  }

  // User Operations

  @GetMapping("/{id}")
  public ResponseEntity<UserDto> getUser(@PathVariable long id) {
    return ResponseEntity.ok(UserMapper.toDto(userService.get(id)));
  }

  @GetMapping("/username/{username}")
  public ResponseEntity<UserDto> getUser(@PathVariable String username) {
    return ResponseEntity.ok(UserMapper.toDto(userService.getByUsername(username)));
  }

  @PostMapping
  public ResponseEntity<UserDto> createUser(@RequestBody UserRequest userRequest) {
    UserBO userBO = UserMapper.toBO(userRequest);
    return ResponseEntity.ok(UserMapper.toDto(userService.create(userBO)));
  }

  @PutMapping("/{id}")
  public ResponseEntity<UserDto> updateUser(
      @PathVariable long id, @RequestBody UserRequest userRequest) {
    UserBO userBO = UserMapper.toBO(userRequest);
    // Ensure the ID from path is used, assuming UserBO treats ID 0 as new or we
    // need to set it.
    // UserMapper.toBO(UserRequest) sets ID to 0. We should create a new BO with
    // correct ID or
    // modify it if possible. UserBO is a record (immutable).
    UserBO userToUpdate = new UserBO(id, userBO.username(), userBO.stacks()); // Re-creating BO with correct ID
    return ResponseEntity.ok(UserMapper.toDto(userService.update(userToUpdate)));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable long id) {
    userService.delete(id);
    return ResponseEntity.noContent().build();
  }

  // LearningStack Operations

  @GetMapping("/{userId}/stacks")
  public ResponseEntity<List<LearningStackDto>> getStacks(@PathVariable long userId) {
    List<LearningStackBO> stacks = userService.getAllLearningStacks(userId);
    return ResponseEntity.ok(stacks.stream().map(LearningStackMapper::toDto).toList());
  }

  @GetMapping("/{userId}/stacks/{stackId}")
  public ResponseEntity<LearningStackDto> getStack(
      @PathVariable long userId, @PathVariable long stackId) {
    return ResponseEntity.ok(
        LearningStackMapper.toDto(userService.getLearningStack(userId, stackId)));
  }

  @PostMapping("/{userId}/stacks")
  public ResponseEntity<LearningStackDto> createStack(
      @PathVariable long userId, @RequestBody LearningStackRequest stackRequest) {
    LearningStackBO stackBO = LearningStackMapper.toBO(stackRequest);
    return ResponseEntity.ok(
        LearningStackMapper.toDto(userService.createLearningStack(userId, stackBO)));
  }

  @PutMapping("/{userId}/stacks/{stackId}")
  public ResponseEntity<LearningStackDto> updateStack(
      @PathVariable long userId,
      @PathVariable long stackId,
      @RequestBody LearningStackRequest stackRequest) {
    LearningStackBO stackBO = LearningStackMapper.toBO(stackRequest);
    return ResponseEntity.ok(
        LearningStackMapper.toDto(userService.updateLearningStack(userId, stackId, stackBO)));
  }

  @DeleteMapping("/{userId}/stacks/{stackId}")
  public ResponseEntity<Void> deleteStack(@PathVariable long userId, @PathVariable long stackId) {
    userService.deleteLearningStack(userId, stackId);
    return ResponseEntity.noContent().build();
  }

  // FlashCard Operations

  @GetMapping("/{userId}/stacks/{stackId}/flashcards")
  public ResponseEntity<List<FlashCardDto>> getFlashCards(
      @PathVariable long userId, @PathVariable long stackId) {
    List<FlashCardBO> cards = userService.getAllFlashCards(userId, stackId);
    return ResponseEntity.ok(cards.stream().map(FlashCardMapper::toDto).toList());
  }

  @GetMapping("/{userId}/stacks/{stackId}/flashcards/{cardId}")
  public ResponseEntity<FlashCardDto> getFlashCard(
      @PathVariable long userId, @PathVariable long stackId, @PathVariable long cardId) {
    return ResponseEntity.ok(
        FlashCardMapper.toDto(userService.getFlashCard(userId, stackId, cardId)));
  }

  @PostMapping("/{userId}/stacks/{stackId}/flashcards")
  public ResponseEntity<FlashCardDto> createFlashCard(
      @PathVariable long userId,
      @PathVariable long stackId,
      @RequestBody FlashCardRequest cardRequest) {
    FlashCardBO cardBO = FlashCardMapper.toBO(cardRequest);
    return ResponseEntity.ok(
        FlashCardMapper.toDto(userService.createFlashCard(userId, stackId, cardBO)));
  }

  @PutMapping("/{userId}/stacks/{stackId}/flashcards/{cardId}")
  public ResponseEntity<FlashCardDto> updateFlashCard(
      @PathVariable long userId,
      @PathVariable long stackId,
      @PathVariable long cardId,
      @RequestBody FlashCardRequest cardRequest) {
    FlashCardBO cardBO = FlashCardMapper.toBO(cardRequest);
    return ResponseEntity.ok(
        FlashCardMapper.toDto(
            userService.updateFlashCard(userId, stackId, cardId, cardBO)));
  }

  @DeleteMapping("/{userId}/stacks/{stackId}/flashcards/{cardId}")
  public ResponseEntity<Void> deleteFlashCard(
      @PathVariable long userId, @PathVariable long stackId, @PathVariable long cardId) {
    userService.deleteFlashCard(userId, stackId, cardId);
    return ResponseEntity.noContent().build();
  }
}
