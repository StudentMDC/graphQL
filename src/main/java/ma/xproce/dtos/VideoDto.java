package ma.xproce.dtos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.xproce.dao.entities.Creator;

import java.util.Date;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VideoDto {
    private String name;
    private String url;
    private String description;
    private Date datePublication;
    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id")
    private Creator creator;
}
