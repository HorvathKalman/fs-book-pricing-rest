package hkc.fs_book_pricing_rest.service;
import hkc.fs_book_pricing_rest.dto.BookResponseDTO;
import hkc.fs_book_pricing_rest.dto.NewBookSaveDTO;
import hkc.fs_book_pricing_rest.dto.SimpleResponseDTO;
import hkc.fs_book_pricing_rest.model.Book;
import hkc.fs_book_pricing_rest.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponseDTO> findAllBooks() {
        List<BookResponseDTO> allBooks = new ArrayList<>();

        Iterable<Book> books = bookRepository.findAll();
        
        for (Book book : books) {
            BookResponseDTO bookDTO  = new BookResponseDTO(
                    book.getId(),
                    book.getTitle(),
                    book.getIsbn(),
                    book.getYear_of_publication(),
                    book.getPages(),
                    book.getLanguage(),
                    book.getGenre(),
                    book.getPrice()
            );
            allBooks.add(bookDTO);
        }
        return allBooks;
    }

    public SimpleResponseDTO saveBook(NewBookSaveDTO newBookSaveDTO) {
        SimpleResponseDTO responseDTO = null;

        if (!isValidISBN(
                newBookSaveDTO.getIsbn(),
                newBookSaveDTO.getYear_of_publication())) {

            return new SimpleResponseDTO("Invalid ISBN!");
        }
        Integer calculatedPrice = calculateByMethods(newBookSaveDTO);

        Book bookForSave = new Book(
                null,
                newBookSaveDTO.getTitle(),
                newBookSaveDTO.getIsbn(),
                newBookSaveDTO.getYear_of_publication(),
                newBookSaveDTO.getPages(),
                newBookSaveDTO.getLanguage(),
                newBookSaveDTO.getGenre(),
                calculatedPrice
        );
        Book savedBook =  bookRepository.save(bookForSave);

        if (savedBook.getId()!=null) {
            responseDTO = new SimpleResponseDTO("OK");
        }
        return new SimpleResponseDTO("ERROR");
    }

    private Integer calculateByMethods(NewBookSaveDTO newBookSaveDTO) {
        Integer calculatedPrice = newBookSaveDTO.getPrice();

        if (newBookSaveDTO.getPrice() == null || newBookSaveDTO.getPages() == null) {
            throw new IllegalArgumentException("Price and page count cannot be null");
        }

        calculatedPrice = calculatePriceByPageNumberFactor(calculatedPrice, newBookSaveDTO.getPages());
        calculatedPrice = calculatePriceByPublicationDate(calculatedPrice, newBookSaveDTO.getYear_of_publication());
        calculatedPrice = calculatePriceByLanguage(calculatedPrice, newBookSaveDTO.getLanguage());
        return calculatedPrice;
    }

    private Integer calculatePriceByPageNumberFactor(Integer price, Integer pageCount) {
        double factor;

        if (pageCount < 50) {
            factor = 0.7;
        } else if (pageCount < 100) {
            factor = 1.0;
        } else if (pageCount < 200) {
            factor = 1.1;
        } else if (pageCount < 300) {
            factor = 1.2;
        } else if (pageCount < 500) {
            factor = 1.3;
        } else {
            factor = 1.5;
        }
        return (int) (price * factor);
    }

    private Integer calculatePriceByPublicationDate(Integer price, Integer publicationYear) {
        Integer specifiedDate = 1990;
        Integer calculatedPrice = price;

        if (publicationYear <= specifiedDate) {
            calculatedPrice += 15;
        }
        return calculatedPrice;
    }

    private Integer calculatePriceByLanguage(Integer price, String language) {
        String specifiedLanguage = "Hungarian";
        Integer calculatedPrice = price;

        if (specifiedLanguage.equals(language)) {
            calculatedPrice = (int) (calculatedPrice * 1.1);
        }
        return calculatedPrice;
    }

    private boolean isValidISBN(String isbn, Integer publicationYear) {

        if (isbn == null || publicationYear == null) {
            return false;
        }

        String cleanISBN = isbn.replace("-", "").replace(" ", "");

        if (!cleanISBN.matches("\\d+")) {
            return false;
        }

        if (publicationYear < 2007) {
            return cleanISBN.length() == 8;
        } else {
            return cleanISBN.length() == 13;
        }
    }

}
