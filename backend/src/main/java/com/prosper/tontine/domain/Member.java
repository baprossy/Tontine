package com.prosper.tontine.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="members")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Member {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank private String firstName;
  @NotBlank private String lastName;

  @NotBlank
  @Column(unique = true, nullable = false)
  private String phone;

  private String email;

  @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
  @JsonIgnore
  @Builder.Default
  private List<Contribution> contributions = new ArrayList<>();
}
