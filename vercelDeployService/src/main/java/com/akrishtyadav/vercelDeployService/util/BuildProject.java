package com.akrishtyadav.vercelDeployService.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
@Component
public class BuildProject {

    public static void buildProject(String id) {
        Path projectDirectory = Paths.get(
                System.getProperty("user.dir"),
                "cloned-repositories",
                id
        ).toAbsolutePath().normalize();

        log.info("Building project started" + id);

        if (!Files.isDirectory(projectDirectory)) {
            throw new IllegalArgumentException(
                    "Project directory does not exist: " + projectDirectory
            );
        }

        runCommand(projectDirectory, "npm", "install");
        runCommand(projectDirectory, "npm", "run", "build");

        log.info("Project build Successfully for id : " + id);
    }

    private static void runCommand(Path directory, String... command) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(command);

            processBuilder.directory(directory.toFile());
            processBuilder.inheritIO(); // shows npm output in your Spring Boot console

            Process process = processBuilder.start();
            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new RuntimeException(
                        "Command failed with exit code " + exitCode
                );
            }

        } catch (IOException exception) {
            throw new RuntimeException(
                    "Could not run npm. Ensure Node.js and npm are installed.",
                    exception
            );
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Build process was interrupted.", exception);
        }
    }

}
