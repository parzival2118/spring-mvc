package net.javaguides.springmvc.helloworld.base.entity;

import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalDateTime;

@MappedSuperclass
@Data
//@EntityListeners({AuditingEntityListener.class})
public class BaseEntity<T> {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private T id;

//    @CreatedBy
//    @Column(
//            nullable = false,
//            updatable = false
//    )
//    private String created_by;
//    @Column(
//            insertable = false
//    )
//    @LastModifiedBy
//    private String last_modify_by;
//    @CreatedDate
//    @Column(
//            nullable = false,
//            updatable = false
//    )
//    private LocalDateTime created_at;
//    @Column(
//            insertable = false
//    )
//    @LastModifiedDate
//    private LocalDateTime last_modify_at;

}
