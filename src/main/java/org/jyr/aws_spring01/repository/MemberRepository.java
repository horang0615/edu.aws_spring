package org.jyr.aws_spring01.repository;

import org.jyr.aws_spring01.dto.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Integer> {
}
