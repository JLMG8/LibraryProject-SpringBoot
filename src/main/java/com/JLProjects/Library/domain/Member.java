package com.JLProjects.Library.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="members")
public class Member {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="member_id_seq")
    private Long id;

    private String full_name;

    private String email;

    private String phone;

    private LocalDate registered_at;

    @OneToMany(
            mappedBy = "members",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Loan> loans;
}
