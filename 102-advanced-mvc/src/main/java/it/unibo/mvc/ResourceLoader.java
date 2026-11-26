package it.unibo.mvc;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringTokenizer;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;

/**
 * Read a given file (specific) and import data from it.
 */
public class ResourceLoader {

    private final String fileToLoad;
    private Map<String, Integer> datas;
    
    /**
     * Creates a ResourceLoader object and set the file to read.
     * 
     * @param givenFile the file to read
     * 
     * @throws FileNotFoundException
     * @throws IOException
     */
    public ResourceLoader(final String givenFile) throws FileNotFoundException, IOException {
        datas = new HashMap<>();
        this.fileToLoad = givenFile;
        this.importData();
    }

    private void importData() throws FileNotFoundException, IOException {
        String line;
        final InputStream inputStream = this.getClass().getResourceAsStream(fileToLoad);
        if(Objects.isNull(inputStream)) {
            throw new IOException("Config resource not found");
        }
        // final InputStream inputStream = new FileInputStream("/home/troopdanz/Documents/uni/oop/java_files/lab10/102-advanced-mvc/src/main/resources/config.yml");
        final BufferedReader wrappedStream = new BufferedReader(
            new InputStreamReader(inputStream, StandardCharsets.UTF_8)
        );

        while (Objects.nonNull(line = wrappedStream.readLine())) {
            StringTokenizer strTokenizer = new StringTokenizer(line, ":");
            datas.put(strTokenizer.nextToken().trim(), Integer.parseInt(strTokenizer.nextToken().trim()));
        }

        wrappedStream.close();
    }

    /**
     * Get the value associated with the given key.
     * 
     * @param key the key associated with te value
     * @return the value
     */
    public Integer getValue(String key) {
        return datas.get(key);
    }

}
