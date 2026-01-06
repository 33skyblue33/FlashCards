package com.github.skyblue.FlashCards.service;

import com.github.skyblue.FlashCards.entity.FlashCard;
import com.github.skyblue.FlashCards.entity.LearningStack;
import com.github.skyblue.FlashCards.entity.User;
import com.github.skyblue.FlashCards.mapper.FlashCardMapper;
import com.github.skyblue.FlashCards.mapper.LearningStackMapper;
import com.github.skyblue.FlashCards.mapper.UserMapper;
import com.github.skyblue.FlashCards.repository.UserRepository;
import com.github.skyblue.FlashCards.service.bos.FlashCardBO;
import com.github.skyblue.FlashCards.service.bos.LearningStackBO;
import com.github.skyblue.FlashCards.service.bos.UserBO;
import java.util.List;

public class UserServiceImpl implements UserService {
  private final UserRepository userRepository;

  public UserServiceImpl(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public UserBO get(long id) {
    return UserMapper.toBO(userRepository.findById((int) id).get());
  }

  @Override
  public UserBO getByUsername(String username) {
    return UserMapper.toBO(userRepository.findByUsername(username));
  }

  @Override
  public UserBO create(UserBO userBO) {
    return UserMapper.toBO(userRepository.save(UserMapper.toEntity(userBO)));
  }

  @Override
  public UserBO update(UserBO userBO) {
    return UserMapper.toBO(userRepository.save(UserMapper.toEntity(userBO)));
  }

  @Override
  public void delete(long id) {
    userRepository.deleteById((int) id);
  }

  @Override
  public LearningStackBO getLearningStack(long id, long learningStackId) {
    User user = userRepository.findById((int) id).get();

    return LearningStackMapper.toBO(
        user.getStacks().stream()
            .filter(stack -> stack.getId() == learningStackId)
            .findFirst()
            .get());
  }

  @Override
  public List<LearningStackBO> getAllLearningStacks(long id) {
    User user = userRepository.findById((int) id).get();

    return user.getStacks().stream().map(LearningStackMapper::toBO).toList();
  }

  @Override
  public LearningStackBO createLearningStack(long id, LearningStackBO learningStackBO) {
    User user = userRepository.findById((int) id).get();
    LearningStack stack = LearningStackMapper.toEntity(learningStackBO);
    user.getStacks().add(stack);
    userRepository.save(user);
    return LearningStackMapper.toBO(stack);
  }

  @Override
  public LearningStackBO updateLearningStack(
      long id, long learningStackId, LearningStackBO learningStackBO) {
    User user = userRepository.findById((int) id).get();
    LearningStack stackData = LearningStackMapper.toEntity(learningStackBO);
    LearningStack stack =
        user.getStacks().stream().filter(l -> l.getId() == learningStackId).findFirst().get();
    stack.setName(stackData.getName());
    stack.setDescription(stackData.getDescription());
    userRepository.save(user);

    return LearningStackMapper.toBO(stack);
  }

  @Override
  public void deleteLearningStack(long id, long learningStackId) {
    User user = userRepository.findById((int) id).get();
    user.getStacks().removeIf(stack -> stack.getId() == learningStackId);
    userRepository.save(user);
  }

  @Override
  public FlashCardBO getFlashCard(long id, long learningStackId, long flashCardId) {
    User user = userRepository.findById((int) id).get();
    LearningStack stack =
        user.getStacks().stream().filter(l -> l.getId() == learningStackId).findFirst().get();
    return FlashCardMapper.toBO(
        stack.getFlashCards().stream().filter(f -> f.getId() == flashCardId).findFirst().get());
  }

  @Override
  public List<FlashCardBO> getAllFlashCards(long id, long learningStackId) {
    User user = userRepository.findById((int) id).get();
    LearningStack stack =
        user.getStacks().stream().filter(l -> l.getId() == learningStackId).findFirst().get();
    return stack.getFlashCards().stream().map(FlashCardMapper::toBO).toList();
  }

  @Override
  public FlashCardBO createFlashCard(long id, long learningStackId, FlashCardBO flashCardBO) {
    User user = userRepository.findById((int) id).get();
    LearningStack stack =
        user.getStacks().stream().filter(l -> l.getId() == learningStackId).findFirst().get();
    FlashCard card = FlashCardMapper.toEntity(flashCardBO);
    stack.getFlashCards().add(card);
    userRepository.save(user);
    return FlashCardMapper.toBO(card);
  }

  @Override
  public FlashCardBO updateFlashCard(
      long id, long learningStackId, long flashCardId, FlashCardBO flashCardBO) {
    User user = userRepository.findById((int) id).get();
    LearningStack stack =
        user.getStacks().stream().filter(l -> l.getId() == learningStackId).findFirst().get();
    FlashCard cardData = FlashCardMapper.toEntity(flashCardBO);
    FlashCard card =
        stack.getFlashCards().stream().filter(f -> f.getId() == flashCardId).findFirst().get();
    card.setQuestion(cardData.getQuestion());
    card.setAnswer(cardData.getAnswer());
    userRepository.save(user);
    return FlashCardMapper.toBO(card);
  }

  @Override
  public void deleteFlashCard(long id, long learningStackId, long flashCardId) {
    User user = userRepository.findById((int) id).get();
    LearningStack stack =
        user.getStacks().stream().filter(l -> l.getId() == learningStackId).findFirst().get();
    stack.getFlashCards().removeIf(card -> card.getId() == flashCardId);
    userRepository.save(user);
  }
}
