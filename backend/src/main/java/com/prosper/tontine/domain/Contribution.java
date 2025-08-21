package com.prosper.tontine.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="contributions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Contribution {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "member_id")
  private Member member;

  @NotNull
  private BigDecimal amount;

  @NotNull
  private LocalDate date;

  private String destination;
  private String description;
}
