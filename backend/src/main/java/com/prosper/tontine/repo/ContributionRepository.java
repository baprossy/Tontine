package com.prosper.tontine.repo;
import com.prosper.tontine.domain.Contribution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.util.List;
public interface ContributionRepository extends JpaRepository<Contribution, Long> {
  List<Contribution> findByMemberId(Long memberId);
  @Query("select coalesce(sum(c.amount), 0) from Contribution c")
  BigDecimal sumAll();
}
