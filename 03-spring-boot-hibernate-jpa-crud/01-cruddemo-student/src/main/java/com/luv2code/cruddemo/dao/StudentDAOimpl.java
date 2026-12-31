package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAOimpl implements StudentDAO{

    // define field for entity manager
    private EntityManager entitymanager;

    // inject entity manager using constructor injection
    @Autowired
    public StudentDAOimpl(EntityManager entitymanager) {
        this.entitymanager = entitymanager;
    }

    // implement save method
    @Override
    @Transactional
    public void save(Student theStudent) {
        entitymanager.persist(theStudent);

    }
}
