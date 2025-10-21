package com.example.LLD.Entity;


import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.time.LocalDateTime;

@MappedSuperclass
public class BaseModel {

    @Id
    int id;
    LocalDateTime createdAt;
    LocalDateTime modifiedAt;
}
