package org.yk.example.quarkus.starting;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    int id;
    String title;
    String author;
    int yearOfPublication;
    String genre;

}
