/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shared;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author prach
 */
@Entity
@Table(name = "levels")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Levels.findAll", query = "SELECT l FROM Levels l"),
    @NamedQuery(name = "Levels.findByLevelId", query = "SELECT l FROM Levels l WHERE l.levelId = :levelId"),
    @NamedQuery(name = "Levels.findByLevelName", query = "SELECT l FROM Levels l WHERE l.levelName = :levelName"),
    @NamedQuery(name = "Levels.findByDifficulty", query = "SELECT l FROM Levels l WHERE l.difficulty = :difficulty"),
    @NamedQuery(name = "Levels.findByTargetWPM", query = "SELECT l FROM Levels l WHERE l.targetWPM = :targetWPM"),
    @NamedQuery(name = "Levels.findByDescription", query = "SELECT l FROM Levels l WHERE l.description = :description")})
public class Levels implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "LevelId")
    private Integer levelId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "LevelName")
    private String levelName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "Difficulty")
    private String difficulty;
    @Basic(optional = false)
    @NotNull
    @Column(name = "TargetWPM")
    private int targetWPM;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "Description")
    private String description;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "levelId")
    private Collection<Levelcontent> levelcontentCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "levelId")
    private Collection<Practicelogs> practicelogsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "levelId")
    private Collection<Userprogress> userprogressCollection;
    
    

    public Levels() {
    }

    public Levels(Integer levelId) {
        this.levelId = levelId;
    }

    public Levels(Integer levelId, String levelName, String difficulty, int targetWPM, String description) {
        this.levelId = levelId;
        this.levelName = levelName;
        this.difficulty = difficulty;
        this.targetWPM = targetWPM;
        this.description = description;
    }

    public Integer getLevelId() {
        return levelId;
    }

    public void setLevelId(Integer levelId) {
        this.levelId = levelId;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public int getTargetWPM() {
        return targetWPM;
    }

    public void setTargetWPM(int targetWPM) {
        this.targetWPM = targetWPM;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @XmlTransient
    public Collection<Levelcontent> getLevelcontentCollection() {
        return levelcontentCollection;
    }

    public void setLevelcontentCollection(Collection<Levelcontent> levelcontentCollection) {
        this.levelcontentCollection = levelcontentCollection;
    }

    @XmlTransient
    public Collection<Practicelogs> getPracticelogsCollection() {
        return practicelogsCollection;
    }

    public void setPracticelogsCollection(Collection<Practicelogs> practicelogsCollection) {
        this.practicelogsCollection = practicelogsCollection;
    }

    @XmlTransient
    public Collection<Userprogress> getUserprogressCollection() {
        return userprogressCollection;
    }

    public void setUserprogressCollection(Collection<Userprogress> userprogressCollection) {
        this.userprogressCollection = userprogressCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (levelId != null ? levelId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Levels)) {
            return false;
        }
        Levels other = (Levels) object;
        if ((this.levelId == null && other.levelId != null) || (this.levelId != null && !this.levelId.equals(other.levelId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "shared.Levels[ levelId=" + levelId + " ]";
    }
    
}
