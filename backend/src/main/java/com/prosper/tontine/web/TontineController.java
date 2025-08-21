package com.prosper.tontine.web;

import com.prosper.tontine.domain.Contribution;
import com.prosper.tontine.domain.Member;
import com.prosper.tontine.repo.ContributionRepository;
import com.prosper.tontine.repo.MemberRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:5173","http://127.0.0.1:5173","http://192.168.1.41:5173"})
public class TontineController {
  private final MemberRepository memberRepo;
  private final ContributionRepository contribRepo;

  public TontineController(MemberRepository m, ContributionRepository c) {
    this.memberRepo = m; this.contribRepo = c;
  }

  @GetMapping("/members")
  public List<Member> members() {
    return memberRepo.findAll(Sort.by("lastName","firstName"));
  }

  @PostMapping("/members")
  @ResponseStatus(HttpStatus.CREATED)
  public Member createMember(@Valid @RequestBody Member m) {
    m.setId(null);
    return memberRepo.save(m);
  }

  @GetMapping("/members/{id}/contributions")
  public List<Contribution> memberContribs(@PathVariable Long id) {
    return contribRepo.findByMemberId(id);
  }

  record CreateContribution(BigDecimal amount, LocalDate date, String destination, String description) {}

  @PostMapping("/members/{id}/contributions")
  @ResponseStatus(HttpStatus.CREATED)
  public Contribution addContrib(@PathVariable Long id, @Valid @RequestBody CreateContribution dto) {
    Member m = memberRepo.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    Contribution c = Contribution.builder()
        .member(m)
        .amount(dto.amount())
        .date(dto.date() != null ? dto.date() : LocalDate.now())
        .destination(dto.destination())
        .description(dto.description())
        .build();
    return contribRepo.save(c);
  }

  @GetMapping("/stats/summary")
  public Map<String,Object> summary() {
    BigDecimal total = contribRepo.sumAll();
    return Map.of(
      "members", memberRepo.count(),
      "contributions", contribRepo.count(),
      "total", total == null ? BigDecimal.ZERO : total
    );
  }
}
