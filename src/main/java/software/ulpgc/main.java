package software.ulpgc;

import software.ulpgc.io.RemoteMovieLoader;
import software.ulpgc.model.Movie;

import java.io.IOException;
import java.util.List;

public class main {
    public static void main(String[] args) throws IOException {
        List<Movie> movies = new RemoteMovieLoader().loadAll();
        System.out.println(movies.size());
    }
}
