package org.example;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Movie {
    @Id
    private int mid;
    @Column
    private String manme;
    @Column
    private String director;

    public Movie(){

    }

    public Movie(int mid, String manme, String director) {
        this.mid = mid;
        this.manme = manme;
        this.director = director;
    }

    public int getMid() {
        return mid;
    }

    public void setMid(int mid) {
        this.mid = mid;
    }

    public String getManme() {
        return manme;
    }

    public void setManme(String manme) {
        this.manme = manme;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "mid=" + mid +
                ", manme='" + manme + '\'' +
                ", director='" + director + '\'' +
                '}';
    }
}
