package ma.xproce.mappers;

import ma.xproce.dao.entities.Creator;
import ma.xproce.dtos.CreatorDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CreatorMapper {
    private ModelMapper modelMapper = new ModelMapper();

    public Creator fromeCreatorDtoToCreator (CreatorDto creatorDto) {
        return modelMapper.map(creatorDto, Creator.class);
    }
}
