package session04_bai3.ptit_cntt1_it211_session04_bai3;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    public ResponseEntity<?> getMovieById(String id){
        return movieRepository.getMovieById(id)
                .map(ResponseEntity::ok) // Nếu tìm thấy, trả về 200 OK + dữ liệu phim
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> findAllMovieWithGenre(String genre){
        if (genre == null || genre.trim().isEmpty()) {
            return ResponseEntity.ok(movieRepository.findAll());
        }
        return ResponseEntity.ok(movieRepository.findAllMovieWithGenre(genre));
    }
}
