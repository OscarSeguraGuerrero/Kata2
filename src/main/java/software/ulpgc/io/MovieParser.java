package software.ulpgc.io;

import software.ulpgc.model.Movie;

public interface MovieParser {
    Movie parse(String str);
}
