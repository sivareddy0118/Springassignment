package org.example;

import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Controller
public class Moviedao {
    private HibernateTemplate hibernateTemplate;

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }

    @Transactional
    public void insert(Movie m){
        hibernateTemplate.persist(m);
    }

    @Transactional
    public void update(Movie m){
        hibernateTemplate.update(m);
    }

    @Transactional
    public void delete(int mid){
        Movie m= hibernateTemplate.get(Movie.class,mid);
        hibernateTemplate.delete(m);
    }

    @Transactional
    public List<Movie> select(){
        List<Movie> list=hibernateTemplate.loadAll(Movie.class);
        return list;
    }
}
