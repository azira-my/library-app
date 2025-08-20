package com.example.library_api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Represents a single book in the library system")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique ID of the book", example = "1")
    private Long id;

    @NotBlank(message = "ISBN is required")
    @Schema(description = "ISBN number of the book", example = "9783-16-148410-0")
    private String isbn;

    @NotBlank(message = "Title is required")
    @Schema(description = "Title of the book", example = "SAP 7")
    private String title;

    @NotBlank(message = "Author is required")
    @Schema(description = "Author of the book", example = "F. Scoot")
    private String author;

    @Schema(description = "Indicates if the book is currently borrowed", example = "false")
    private boolean borrowed = false;
   

}
