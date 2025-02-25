package net.javaguides.springmvc.helloworld.dao.wel;
import net.javaguides.springmvc.helloworld.model.HelloWorld;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HelloWorldRepo extends JpaRepository<HelloWorld,Integer>{

}
