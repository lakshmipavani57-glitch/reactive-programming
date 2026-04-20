package com.practice.sec02.assessment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * NOTE: If we want to perform SOME OPERATION after subscribe ->
 * means return a MONO which performs that SOME OPERATION
 */
public class FileServiceImpl implements FileService {

    private static final Logger log = LoggerFactory.getLogger(FileServiceImpl.class);
    private static final Path PATH = Path.of("src/main/resources/sec02");

    @Override
    public Mono<String> read(String fileName) {
        //Files.readString(PATH.resolve(fileName));
        return Mono.fromCallable(() -> Files.readString(PATH.resolve(fileName)));
    }

    @Override
    public Mono<Void> write(String fileName, String content) {
        //Files.writeString(PATH.resolve(fileName), content);
        return Mono.fromRunnable(() -> {
            try {
                Files.writeString(PATH.resolve(fileName), content);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }); // Here we want to return void - means we should use fromRunnable, but fromRunnable cannot handle checked exception
        //so we are handling explicitly
    }

    @Override
    public Mono<Void> delete(String fileName) {
        //Files.delete(PATH.resolve(fileName));
        return Mono.fromRunnable(() -> {
            try {
                Files.delete(PATH.resolve(fileName));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
