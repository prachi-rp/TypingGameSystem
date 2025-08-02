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
@Table(name = "practicelogs")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Practicelogs.findAll", query = "SELECT p FROM Practicelogs p"),
    @NamedQuery(name = "Practicelogs.findByLogId", query = "SELECT p FROM Practicelogs p WHERE p.logId = :logId"),
    @NamedQuery(name = "Practicelogs.findByStartTime", query = "SELECT p FROM Practicelogs p WHERE p.startTime = :startTime"),
    @NamedQuery(name = "Practicelogs.findByEndTime", query = "SELECT p FROM Practicelogs p WHERE p.endTime = :endTime"),
    @NamedQuery(name = "Practicelogs.findByWpm", query = "SELECT p FROM Practicelogs p WHERE p.wpm = :wpm"),
    @NamedQuery(name = "Practicelogs.findByAccuracy", query = "SELECT p FROM Practicelogs p WHERE p.accuracy = :accuracy")})
public class Practicelogs implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "LogId")
    private Integer logId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "StartTime")
    private String startTime;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "EndTime")
    private String endTime;
    @Basic(optional = false)
    @NotNull
    @Column(name = "WPM")
    private int wpm;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Accuracy")
    private float accuracy;
    @JoinColumn(name = "LevelId", referencedColumnName = "LevelId")
    @ManyToOne(optional = false)
    private Levels levelId;
    @JoinColumn(name = "UserId", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users userId;

    public Practicelogs() {
    }

    public Practicelogs(Integer logId) {
        this.logId = logId;
    }

    public Practicelogs(Integer logId, String startTime, String endTime, int wpm, float accuracy) {
        this.logId = logId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.wpm = wpm;
        this.accuracy = accuracy;
    }

    public Integer getLogId() {
        return logId;
    }

    public void setLogId(Integer logId) {
        this.logId = logId;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public int getWpm() {
        return wpm;
    }

    public void setWpm(int wpm) {
        this.wpm = wpm;
    }

    public float getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(float accuracy) {
        this.accuracy = accuracy;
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
        hash += (logId != null ? logId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Practicelogs)) {
            return false;
        }
        Practicelogs other = (Practicelogs) object;
        if ((this.logId == null && other.logId != null) || (this.logId != null && !this.logId.equals(other.logId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "shared.Practicelogs[ logId=" + logId + " ]";
    }
    
}
