package org.example.boot.repository;

import org.example.boot.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    @Modifying
    @Query("update User set age =:age, name=:name, mail=:mail where id =:id  ")
    void update(int id, User user);

}
