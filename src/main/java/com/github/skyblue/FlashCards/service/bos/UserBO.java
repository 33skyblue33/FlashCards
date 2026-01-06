package com.github.skyblue.FlashCards.service.bos;

import java.util.List;

public record UserBO(long id, String username, List<LearningStackBO> stacks) {}
