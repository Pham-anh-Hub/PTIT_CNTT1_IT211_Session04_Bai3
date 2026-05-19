package session04_bai3.ptit_cntt1_it211_session04_bai3;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie, String> {


    @Query("""
        select m from Movie m where m.movieId = :id
        """)
    Optional<Movie> getMovieById(@Param("id") String id);

    @Query("""
        select m from Movie m where m.genre = :genre
        """)
    List<Movie> findAllMovieWithGenre(@Param("genre") String genre);
}
