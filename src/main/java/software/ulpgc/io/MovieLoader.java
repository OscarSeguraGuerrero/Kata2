package software.ulpgc.io;

import software.ulpgc.model.Movie;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

public interface MovieLoader {
    List<Movie> loadAll() throws IOException;
}
