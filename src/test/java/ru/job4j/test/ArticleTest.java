package ru.job4j.test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArticleTest {
    @Test
    public void whenLineGnrTrue() {
        assertTrue(
                Article.generateBy(
                        "Мама мыла раму и окно",
                        "мыла окно"
                )
        );
    }

    @Test
    public void whenLineGnrFalse() {
        assertFalse(
                Article.generateBy(
                        "Мама мыла раму и окно",
                        "мыла пол"
                )
        );
    }

    @Test
    public void whenLongTextTrue() {
        assertTrue(
                Article.generateBy(
                        "Когда не в шутку занемог, "
                                + "Мой дядя самых честных правил, "
                                + "Он уважать себя заставил "
                                + "И лучше выдумать не мог. "
                                + "Его пример другим наука; "
                                + "Но, боже мой, какая скука "
                                + "С больным сидеть и день и ночь, "
                                + "Не отходя ни шагу прочь! "
                                + "Какое низкое коварство "
                                + "Полуживого забавлять, "
                                + "Ему подушки поправлять, "
                                + "Печально подносить лекарство, "
                                + "Вздыхать и думать про себя: "
                                + "Когда же черт возьмет тебя!",
                        "Мой дядя мог думать про тебя и день и ночь"
                )
        );
    }

    @Test
    public void whenLongTextFalse() {
        assertFalse(
                Article.generateBy("Мой дядя самых честных правил, " + "Когда не в шутку занемог, " + "Он уважать себя заставил " + "И лучше выдумать не мог. " + "Его пример другим наука; " + "Но, боже мой, какая скука " + "Не отходя ни шагу прочь! " + "С больным сидеть и день и ночь, " + "Какое низкое коварство " + "Полуживого забавлять, " + "Ему подушки поправлять, " + "Печально подносить лекарство, " + "Вздыхать и думать про себя: " + "Когда же черт возьмет тебя!", "Мой дядя мог думать про Linux и Java день и ночь")
        );
    }

}