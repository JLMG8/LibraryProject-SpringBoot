package com.JLProjects.Library.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="books")
public class Book {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="author_id_seq")
    private Long id;

    private String isbn;

    private String title;

    private String genre;

    private Integer year_published;

    private Integer available_copies;

    @ManyToOne
    @JoinColumn(name="author_id")
    private Author author;

    @OneToMany(
            mappedBy = "book",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Loan> loans;



}
