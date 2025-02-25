package net.javaguides.springmvc.helloworld.model;

import com.sun.istack.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Table(name = "welcome")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HelloWorld {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	@Column
	@NotNull
	private String message;
	@Column
	private String dateTime;
//	public String getMessage() {
//		return message;
//	}
//	public void setMessage(String message) {
//		this.message = message;
//	}
//	public String getDateTime() {
//		return dateTime;
//	}
//	public void setDateTime(String dateTime) {
//		this.dateTime = dateTime;
//	}
//
//	public Integer getId() {
//		return id;
//	}
//
//	public void setId(Integer id) {
//		this.id = id;
//	}
}
