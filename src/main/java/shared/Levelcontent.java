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
@Table(name = "levelcontent")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Levelcontent.findAll", query = "SELECT l FROM Levelcontent l"),
    @NamedQuery(name = "Levelcontent.findByContentId", query = "SELECT l FROM Levelcontent l WHERE l.contentId = :contentId"),
    @NamedQuery(name = "Levelcontent.findByContent", query = "SELECT l FROM Levelcontent l WHERE l.content = :content")})
public class Levelcontent implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ContentId")
    private Integer contentId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "Content")
    private String content;
    @JoinColumn(name = "LevelId", referencedColumnName = "LevelId")
    @ManyToOne(optional = false)
    private Levels levelId;

    public Levelcontent() {
    }

    public Levelcontent(Integer contentId) {
        this.contentId = contentId;
    }

    public Levelcontent(Integer contentId, String content) {
        this.contentId = contentId;
        this.content = content;
    }

    public Integer getContentId() {
        return contentId;
    }

    public void setContentId(Integer contentId) {
        this.contentId = contentId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Levels getLevelId() {
        return levelId;
    }

    public void setLevelId(Levels levelId) {
        this.levelId = levelId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (contentId != null ? contentId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Levelcontent)) {
            return false;
        }
        Levelcontent other = (Levelcontent) object;
        if ((this.contentId == null && other.contentId != null) || (this.contentId != null && !this.contentId.equals(other.contentId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "shared.Levelcontent[ contentId=" + contentId + " ]";
    }
    
}
