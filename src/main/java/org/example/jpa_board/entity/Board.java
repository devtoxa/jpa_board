package org.example.jpa_board.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter  @Setter
@EntityListeners(AuditingEntityListener.class)
@Table(name = "jpa_board")
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long num;
    private  String title;
    private String content;
    @CreatedDate
    private LocalDateTime regdate;
    @LastModifiedDate
    private LocalDateTime updatedate;
    private int hitcount;   //private Long hitcount
    private int replyCnt;

    @OneToMany(mappedBy = "board")
    @JsonIgnoreProperties("board")
    private List<Comment> comments;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // 필드 hitcount, replyCnt 가 기본데이터형이 아닌 클래스로 선언되었다면
    // 기본값이 null 들어가므로 숫자 0으로 초기화 시킨 구문

//    @PrePersist
//    public void prePersist(){
//        this.hitcount = this.hitcount == null ? 0 : this.hitcount;
//        this.replyCnt = this.replyCnt == null ? 0 : this.replyCnt;
//
//    }
}
