package net.javaguides.springmvc.helloworld.base.dao;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SuperRepo<T,ID> extends JpaRepository<T,ID> {
}
