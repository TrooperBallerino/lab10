package it.unibo.mvc;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringTokenizer;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileInputStream;

/**
 * Read a given file (specific) and import data from it.
 */
public class ResourceLoader {

    private final String fileToLoad;
    private final Map<String, Integer> datas;

    /**
     * Creates a ResourceLoader object and set the file to read.
     * 
     * @param givenFile the file to read
     * @throws FileNotFoundException if the file could not have been found
     * @throws IOException if an error occured during the closing operation
     */
    public ResourceLoader(final String givenFile) throws FileNotFoundException, IOException {
        datas = new HashMap<>();
        this.fileToLoad =
            "/home/troopdanz/Documents/uni/oop/java_files/lab10/102-advanced-mvc/src/main/resources/"
            + givenFile;
        this.importData();
    }

    private void importData() throws FileNotFoundException, IOException {
        // final InputStream inputStream = this.getClass().getResourceAsStream(fileToLoad);
        try (
            BufferedReader wrappedStream = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileToLoad), StandardCharsets.UTF_8)
            )
        ) {
            String line = wrappedStream.readLine();
            while (Objects.nonNull(line)) {
                final StringTokenizer strTokenizer = new StringTokenizer(line, ":");
                datas.put(strTokenizer.nextToken().trim(), Integer.parseInt(strTokenizer.nextToken().trim()));
                line = wrappedStream.readLine();
            }
        }
    }

    /**
     * Get the value associated with the given key.
     * 
     * @param key the key associated with te value
     * @return the value
     */
    public Integer getValue(final String key) {
        return datas.get(key);
    }

}
