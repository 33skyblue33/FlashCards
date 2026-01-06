package com.github.skyblue.FlashCards.service;

import com.github.skyblue.FlashCards.service.bos.FlashCardBO;
import com.github.skyblue.FlashCards.service.bos.LearningStackBO;
import com.github.skyblue.FlashCards.service.bos.UserBO;
import java.util.List;

public interface UserService {

  UserBO get(long id);

  UserBO getByUsername(String username);

  UserBO create(UserBO userBO);

  UserBO update(UserBO userBO);

  void delete(long id);

  LearningStackBO getLearningStack(long id, long learningStackId);

  List<LearningStackBO> getAllLearningStacks(long id);

  LearningStackBO createLearningStack(long id, LearningStackBO learningStackBO);

  LearningStackBO updateLearningStack(
      long id, long learningStackId, LearningStackBO learningStackBO);

  void deleteLearningStack(long id, long learningStackId);

  FlashCardBO getFlashCard(long id, long learningStackId, long flashCardId);

  List<FlashCardBO> getAllFlashCards(long id, long learningStackId);

  FlashCardBO createFlashCard(long id, long learningStackId, FlashCardBO flashCardBO);

  FlashCardBO updateFlashCard(
      long id, long learningStackId, long flashCardId, FlashCardBO flashCardBO);

  void deleteFlashCard(long id, long learningStackId, long flashCardId);
}
