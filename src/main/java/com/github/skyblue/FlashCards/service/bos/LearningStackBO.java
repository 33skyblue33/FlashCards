package com.github.skyblue.FlashCards.service.bos;

import java.util.List;

public record LearningStackBO(
    long id, String name, String description, List<FlashCardBO> flashCards) {}
