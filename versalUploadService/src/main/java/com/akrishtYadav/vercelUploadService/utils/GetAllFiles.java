package com.akrishtYadav.vercelUploadService.utils;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

@Component
public class GetAllFiles {

    public ArrayList<String> getAllFiles(String folderPath) {
        ArrayList<String> list = new ArrayList<>();
        Path root = Paths.get(folderPath);

        try (var paths = Files.walk(root)) {
            paths.filter(Files::isRegularFile)
                    .map(path -> path.toAbsolutePath().toString())
                    .forEach(list::add);
        } catch (IOException e) {
            throw new RuntimeException("Could not read files from: " + folderPath, e);
        }

        return list;
    }

}
