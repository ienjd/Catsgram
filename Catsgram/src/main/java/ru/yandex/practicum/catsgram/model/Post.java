package ru.yandex.practicum.catsgram.model;

import lombok.*;

import java.time.Instant;

@Data
@EqualsAndHashCode(of = {"id"})
@ToString
public class Post {

    Long id;

    long authorId;

    String description;

    Instant postDate;
}
