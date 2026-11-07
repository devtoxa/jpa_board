package org.example.jpa_board.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;


@EntityListeners(AuditingEntityListener.class)
@Getter  @Setter
@Entity
@Table(name = "jpa_comment")
public class Comment {
    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cnum;
    private String content;
    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd", timezone="Asia/Seoul")
    private LocalDateTime regdate;

    //User ==>userid
    @ManyToOne
    @JoinColumn(name = "user_id")
    private  User user;

    //Board  ==>bnum
    @ManyToOne
    @JoinColumn(name = "bnum")
    private Board board;
}
