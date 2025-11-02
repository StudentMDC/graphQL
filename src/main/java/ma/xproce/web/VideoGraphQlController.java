package ma.xproce.web;

import ma.xproce.dao.entities.Creator;
import ma.xproce.dao.entities.Video;
import ma.xproce.dao.repositories.*;
import ma.xproce.dtos.CreatorDto;
import ma.xproce.dtos.VideoDto;
import ma.xproce.mappers.CreatorMapper;
import ma.xproce.mappers.VideoMapper;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class VideoGraphQlController {
    private CreatorRepository creatorRepository;
    private VideoRepository videoRepository;
    private CreatorMapper creatorMapper;
    private VideoMapper videoMapper;

    VideoGraphQlController(CreatorRepository creatorRepository, VideoRepository videoRepository) {
        this.creatorRepository = creatorRepository;
        this.videoRepository = videoRepository;
    }

    @QueryMapping
    public List<Video> videoList() {
        return videoRepository.findAll();
    }

    @QueryMapping
    public Creator creatorById(@Argument Long id) {
        return creatorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Creator %s not found", id)));
    }

    @MutationMapping
    public Creator saveCreator(@Argument CreatorDto creator) {
        return creatorRepository.save(this.creatorMapper.fromeCreatorDtoToCreator(creator));
    }

    @MutationMapping
    public Video saveVideo(@Argument VideoDto video) {
        return videoRepository.save(this.videoMapper.fromeVideoDtoToVideo(video));
    }

}