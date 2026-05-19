package session04_bai3.ptit_cntt1_it211_session04_bai3;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList; import java.util.List;


@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @GetMapping
    public ResponseEntity<?> getAllMovies(@RequestParam(name = "genre", defaultValue = "") String genre){;
        return movieService.findAllMovieWithGenre(genre);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMovieWithId(@PathVariable("id") String id){
        return movieService.getMovieById(id);
    }

}