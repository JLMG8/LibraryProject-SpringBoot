package com.JLProjects.Library.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="authors")
public class Author {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="author_id_seq")
    private Long id;

    private String first_name;

    private String last_name;

    private String nationality;

    private LocalDate birth_date;

    @OneToMany(
            mappedBy = "author",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Book> books;

}
