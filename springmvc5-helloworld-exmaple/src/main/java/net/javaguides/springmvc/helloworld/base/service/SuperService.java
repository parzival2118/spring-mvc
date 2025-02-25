package net.javaguides.springmvc.helloworld.base.service;

import lombok.RequiredArgsConstructor;
import net.javaguides.springmvc.helloworld.base.dao.SuperRepo;

import javax.transaction.Transactional;
import java.util.Optional;

@RequiredArgsConstructor
public class SuperService<T,ID> {
    private final SuperRepo<T,ID> superRepo;

    public T getEntity(ID id){
        if(superRepo.findById(id).isPresent()){
            return superRepo.findById(id).get();
        }
        return null;
    }
    @Transactional
    public void addEntity(T entity){
        superRepo.save(entity);
    }
    public void deleteEntity(ID id){
        superRepo.deleteById(id);
    }
    public void updateEntity(T entity){
        superRepo.save(entity);
    }
}
