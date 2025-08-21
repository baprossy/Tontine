package com.prosper.tontine.repo;
import com.prosper.tontine.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MemberRepository extends JpaRepository<Member, Long> {}
