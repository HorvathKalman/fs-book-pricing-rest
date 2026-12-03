package hkc.fs_book_pricing_rest.dto;

public class BookResponseDTO {

    private Integer id;
    private String title;
    private String isbn;
    private Integer year_of_publication;
    private Integer pages;
    private String language;
    private String genre;
    private Integer price;

    public BookResponseDTO(Integer id, String title, String isbn, Integer year_of_publication, Integer pages, String language, String genre, Integer price) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.year_of_publication = year_of_publication;
        this.pages = pages;
        this.language = language;
        this.genre = genre;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getYear_of_publication() {
        return year_of_publication;
    }

    public void setYear_of_publication(Integer year_of_publication) {
        this.year_of_publication = year_of_publication;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}