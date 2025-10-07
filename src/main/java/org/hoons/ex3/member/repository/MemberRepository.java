package org.hoons.ex3.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.hoons.ex3.member.entity.MemberEntity;

public interface MemberRepository extends JpaRepository<MemberEntity, String> {
    
}
