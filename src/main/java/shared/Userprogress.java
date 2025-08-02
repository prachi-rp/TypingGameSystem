/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shared;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author prach
 */
@Entity
@Table(name = "userprogress")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Userprogress.findAll", query = "SELECT u FROM Userprogress u"),
    @NamedQuery(name = "Userprogress.findByProgressId", query = "SELECT u FROM Userprogress u WHERE u.progressId = :progressId"),
    @NamedQuery(name = "Userprogress.findByStarsEarned", query = "SELECT u FROM Userprogress u WHERE u.starsEarned = :starsEarned"),
    @NamedQuery(name = "Userprogress.findByWpm", query = "SELECT u FROM Userprogress u WHERE u.wpm = :wpm"),
    @NamedQuery(name = "Userprogress.findByHighScore", query = "SELECT u FROM Userprogress u WHERE u.highScore = :highScore"),
    @NamedQuery(name = "Userprogress.findByPracticeTime", query = "SELECT u FROM Userprogress u WHERE u.practiceTime = :practiceTime")})
public class Userprogress implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ProgressId")
    private Integer progressId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "StarsEarned")
    private int starsEarned;
    @Basic(optional = false)
    @NotNull
    @Column(name = "WPM")
    private int wpm;
    @Basic(optional = false)
    @NotNull
    @Column(name = "HighScore")
    private int highScore;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "PracticeTime")
    private String practiceTime;
    @JoinColumn(name = "LevelId", referencedColumnName = "LevelId")
    @ManyToOne(optional = false)
    private Levels levelId;
    @JoinColumn(name = "UserId", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users userId;

    public Userprogress() {
    }

    public Userprogress(Integer progressId) {
        this.progressId = progressId;
    }

    public Userprogress(Integer progressId, int starsEarned, int wpm, int highScore, String practiceTime) {
        this.progressId = progressId;
        this.starsEarned = starsEarned;
        this.wpm = wpm;
        this.highScore = highScore;
        this.practiceTime = practiceTime;
    }

    public Integer getProgressId() {
        return progressId;
    }

    public void setProgressId(Integer progressId) {
        this.progressId = progressId;
    }

    public int getStarsEarned() {
        return starsEarned;
    }

    public void setStarsEarned(int starsEarned) {
        this.starsEarned = starsEarned;
    }

    public int getWpm() {
        return wpm;
    }

    public void setWpm(int wpm) {
        this.wpm = wpm;
    }

    public int getHighScore() {
        return highScore;
    }

    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }

    public String getPracticeTime() {
        return practiceTime;
    }

    public void setPracticeTime(String practiceTime) {
        this.practiceTime = practiceTime;
    }

    public Levels getLevelId() {
        return levelId;
    }

    public void setLevelId(Levels levelId) {
        this.levelId = levelId;
    }

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (progressId != null ? progressId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Userprogress)) {
            return false;
        }
        Userprogress other = (Userprogress) object;
        if ((this.progressId == null && other.progressId != null) || (this.progressId != null && !this.progressId.equals(other.progressId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "shared.Userprogress[ progressId=" + progressId + " ]";
    }
    
}
