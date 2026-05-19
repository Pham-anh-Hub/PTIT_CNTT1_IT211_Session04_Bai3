package session04_bai3.ptit_cntt1_it211_session04_bai3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class PtitCntt1It211Session04Bai3Application {

    public static void main(String[] args) {
        SpringApplication.run(PtitCntt1It211Session04Bai3Application.class, args);
    }

    @Bean
    public CommandLineRunner runner(MovieRepository movieRepository){
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        return args -> {
            movieRepository.saveAll(movies);
        };
    }

}
