package com.practice.sec02.assessment;

import com.practice.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestAssignment {

    private static final Logger log = LoggerFactory.getLogger(TestAssignment.class);

    public static void main(String[] args) {
        var fileService = new FileServiceImpl();

        fileService.read("file.txt")
                .subscribe(Util.subscriber());

        fileService.write("file_write.txt", "Writing text to file")
                .subscribe(Util.subscriber());

        fileService.delete("file1.txt")
                .subscribe(Util.subscriber());
    }
}
