package ru.developer.spring.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "Innovations")
public class Innovation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @Column(nullable = false, length = 100)
    private String nameInnovation;

    @Column(nullable = false, length = 300)
    private String relevance;

    @Column(nullable = false, length = 300)
    private String solution;

    @Column(nullable = false, length = 300)
    private String efficiency;

    @Column(nullable = false, length = 300)
    private String building;

    @Column(nullable = false, length = 9)
    private String assetNumber;

    @Column(nullable = false, length = 100)
    private String author;

    @Column(nullable = false, length = 100)
    private String assisting;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;  }

    public Long getOwnerId() {
        return ownerId;
    }

    public String getNameInnovation() {
        return nameInnovation;
    }

    public String getRelevance() { return relevance;    }

    public String getSolution() { return solution; }

    public String getEfficiency() { return efficiency; }

    public String getBuilding() { return building; }

    public String getAssetNumber() { return assetNumber; }

    public String getAuthor() { return author; }

    public String getAssisting() { return assisting; }

    public void setNameInnovation(String nameInnovation) {
        this.nameInnovation = nameInnovation; }

    public void setRelevance(String relevance) {this.relevance = relevance; }

    public void setSolution(String solution) { this.solution = solution; }

    public void setEfficiency(String efficiency) { this.efficiency = efficiency; }

    public void setBuilding(String building) { this.building = building; }

    public void setAssetNumber(String assetNumber) { this.assetNumber = assetNumber; }

    public void setAuthor(String author) { this.author = author; }

    public void setAssisting(String assisting) { this.assisting = assisting; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Innovation)) return false;

        Innovation that = (Innovation) o;
        return Objects.equals(this.id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
    }

}