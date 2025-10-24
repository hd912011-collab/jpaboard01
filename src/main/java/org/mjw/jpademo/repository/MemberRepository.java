package org.mjw.jpademo.repository;

import org.mjw.jpademo.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    Member findByName(String name);
    //Member findByUserName(String userName);
    List<Member> findByNameLike(String name);
}
