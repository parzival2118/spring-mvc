package net.javaguides.springmvc.helloworld.model.book;

import lombok.Builder;
import lombok.Data;
import net.javaguides.springmvc.helloworld.base.entity.BaseEntity;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="book")
@Data
@Builder
public class Book extends BaseEntity<Integer> {
    private String book_name;
    private String author;
}
