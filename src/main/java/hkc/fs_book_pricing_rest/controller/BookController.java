package hkc.fs_book_pricing_rest.controller;

import hkc.fs_book_pricing_rest.dto.BookResponseDTO;
import hkc.fs_book_pricing_rest.dto.NewBookSaveDTO;
import hkc.fs_book_pricing_rest.dto.SimpleResponseDTO;
import hkc.fs_book_pricing_rest.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping ("/")
    public ResponseEntity<List<BookResponseDTO>> findAll() {
        List<BookResponseDTO> allBooks = bookService.findAllBooks();
        return ResponseEntity.ok(allBooks);
    }

    @PostMapping ("/books/save")
    public ResponseEntity<SimpleResponseDTO> saveBook(@RequestBody NewBookSaveDTO newBookSaveDTO) {
        SimpleResponseDTO responseDTO = bookService.saveBook(newBookSaveDTO);
        return ResponseEntity.ok(responseDTO);
    }

}
