package net.javaguides.springmvc.helloworld.model.student;

import lombok.*;
import net.javaguides.springmvc.helloworld.base.entity.BaseEntity;
import net.javaguides.springmvc.helloworld.model.book.Book;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name="student")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Student extends BaseEntity<Integer> {

    private String name;
    private String gender;

    @ManyToMany
    @JoinTable(
            name = "std_book",
            joinColumns =@JoinColumn(name = "std_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private Set<Book> books;
}
