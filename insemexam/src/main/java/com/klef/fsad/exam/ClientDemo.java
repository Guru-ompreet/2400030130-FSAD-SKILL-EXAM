package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    LibraryRepository repo;

    @Override
    public void run(String... args) throws Exception {

        // INSERT
        Library l = new Library();
        l.setName("Java Book");
        l.setDescription("Programming Book");
        l.setDate("10-03-2026");
        l.setStatus("Available");

        repo.save(l);
        System.out.println("Record Inserted");

        // DELETE
        repo.deleteById(1);
        System.out.println("Record Deleted");
    }
}