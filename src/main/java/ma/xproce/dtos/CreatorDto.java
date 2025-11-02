package ma.xproce.dtos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.xproce.dao.entities.Video;

import java.util.Collection;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreatorDto {
    private String name;
    private String email;
    @OneToMany(mappedBy = "creator")
    private Collection<Video> videos;
}
