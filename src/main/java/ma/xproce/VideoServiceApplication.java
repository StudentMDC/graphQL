package ma.xproce;

import ma.xproce.dao.entities.Creator;
import ma.xproce.dao.entities.Video;
import ma.xproce.dao.repositories.CreatorRepository;
import ma.xproce.dao.repositories.VideoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class VideoServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VideoServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(VideoRepository videoRepository,
                            CreatorRepository creatorRepository) {
        return args -> {

            // Creators
            Creator creator1 = Creator.builder()
                    .email("c1@ma.ma")
                    .name("c1")
                    .build();
            Creator creator2 = Creator.builder()
                    .email("c2@ma.ma")
                    .name("c2")
                    .build();
            creatorRepository.save(creator1);
            creatorRepository.save(creator2);

            //  Videos
            Video video1 = Video.builder()
                    .name("v1")
                    .url("v1.com")
                    .description("description")
                    .datePublication(new Date())
                    .creator(creator1)
                    .build();
            Video video2 = Video.builder()
                    .name("v2")
                    .url("v2.com")
                    .description("description")
                    .datePublication(new Date())
                    .creator(creator1)
                    .build();
            Video video3 = Video.builder()
                    .name("v3")
                    .url("v3.com")
                    .description("description")
                    .datePublication(new Date())
                    .creator(creator2)
                    .build();
            videoRepository.save(video1);
            videoRepository.save(video2);
            videoRepository.save(video3);
        };
    }

}
