package ma.xproce.mappers;

import ma.xproce.dao.entities.Video;
import ma.xproce.dtos.VideoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class VideoMapper {
    private ModelMapper modelMapper = new ModelMapper();

    public Video fromeVideoDtoToVideo (VideoDto videoDto) {
        return modelMapper.map(videoDto, Video.class);
    }

}
