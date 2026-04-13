package com.JLProjects.Library.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="loans")
public class Loan {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="author_id_seq")
    private Long id;

    private LocalDate loan_date;

    private LocalDate due_date;

    private LocalDate returned_at;

    private String status;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "book_isbn")
    private Book book;

}
