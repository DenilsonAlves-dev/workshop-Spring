package com.denilsonalves.workshopmongo.dto;

import com.denilsonalves.workshopmongo.domain.User;
import org.springframework.data.annotation.Id;

import java.io.Serializable;

public class AuthorDTO implements Serializable {
    private static final long versionUID = 1L;

    @Id
    private String id;
    private String name;

    public AuthorDTO() {
    }

    public AuthorDTO(User obj) {
        id = obj.getId();
        name = obj.getName();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
