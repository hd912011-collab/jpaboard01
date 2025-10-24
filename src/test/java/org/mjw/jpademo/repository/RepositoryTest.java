package org.mjw.jpademo.repository;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.mjw.jpademo.domain.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import javax.sql.DataSource;
import java.util.List;
import java.util.Optional;

@SpringBootTest
@Log4j2
public class RepositoryTest {
    @Autowired
    private DataSource dataSoure;
    @Autowired
    private MemberRepository memberRepository;
    @Test
    public void MemberInsertTest(){
        Member member = Member.builder()
                .name("고길동")
                .password("123456")
                .email("abcd6@naver.com")
                .addr("부산진구")
                .build();
        memberRepository.save(member);
    }
    @Test
    public void pageListTest(){
        Page<Member> memberPage = memberRepository.findAll(PageRequest.of(0, 3, Sort.by("id").descending()));
        List<Member> members=memberPage.getContent();
        int totalPage=memberPage.getTotalPages();
        log.info("totalPage:{}",totalPage);
        for(Member member:members){
            log.info(member);
        }
    }
    @Test
    public void findAll(){
        List<Member> members = memberRepository.findAll();
        for (Member member : members){
            log.info(member.toString());
        }
    }
    @Test
    public void findById(){
        Optional<Member> member = memberRepository.findById(1L);
        Member member2 = memberRepository.findById(2L).get();
        Member member3 = memberRepository.findById(3L).orElse(null);
        log.info(member);
        log.info(member2);
        log.info(member3);
    }
    @Test
    public void updateMember(){
        Member member = memberRepository.findById(2L).get();
        member.setPassword("abcd");
        member.setAddr("부산광역시 남구");
        memberRepository.save(member);
    }
    @Test
    public void deleteMember(){
        memberRepository.deleteById(1L);
    }
    @Test
    public void findByName(){
        Member member=memberRepository.findByName("홍길동");
        log.info(member.toString());
    }
    @Test
    public void findByNameLike(){
        List<Member> members=memberRepository.findByNameLike("길동");
        for (Member member : members){
            log.info(member.toString());
        }
    }

}
