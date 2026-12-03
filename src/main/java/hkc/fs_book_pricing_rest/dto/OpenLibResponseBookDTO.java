package hkc.fs_book_pricing_rest.dto;

public class OpenLibResponseBookDTO {

    private Integer publish_date;
    private Integer number_of_pages;
    private String languages;

    public OpenLibResponseBookDTO(Integer publish_date, Integer number_of_pages, String languages) {
        this.publish_date = publish_date;
        this.number_of_pages = number_of_pages;
        this.languages = languages;
    }

    public Integer getPublish_date() {
        return publish_date;
    }

    public void setPublish_date(Integer publish_date) {
        this.publish_date = publish_date;
    }

    public Integer getNumber_of_pages() {
        return number_of_pages;
    }

    public void setNumber_of_pages(Integer number_of_pages) {
        this.number_of_pages = number_of_pages;
    }

    public String getLanguages() {
        return languages;
    }

    public void setLanguages(String languages) {
        this.languages = languages;
    }
}