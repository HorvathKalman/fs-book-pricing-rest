package hkc.fs_book_pricing_rest.service;
import hkc.fs_book_pricing_rest.dto.BookResponseDTO;
import hkc.fs_book_pricing_rest.dto.NewBookSaveDTO;
import hkc.fs_book_pricing_rest.dto.OpenLibResponseBookDTO;
import hkc.fs_book_pricing_rest.dto.SimpleResponseDTO;
import hkc.fs_book_pricing_rest.model.Book;
import hkc.fs_book_pricing_rest.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.ArrayList;
import java.util.List;

@Service
public class OpenLibraryOrgService {

    private final RestClient restClient;

    @Autowired
    public OpenLibraryOrgService() {
        restClient = RestClient.create();
    }

    public OpenLibResponseBookDTO getBookByIsbn(String isbn) throws RestClientException {
        OpenLibResponseBookDTO  openLibResponseBookDTO = null;

        Book book = restClient.get()
                .uri("https://openlibrary.org/books/"+isbn+"/.json")
                .retrieve()
                .body(Book.class);

        if (book != null) {
            openLibResponseBookDTO = new OpenLibResponseBookDTO(

            )


        }
    }

}