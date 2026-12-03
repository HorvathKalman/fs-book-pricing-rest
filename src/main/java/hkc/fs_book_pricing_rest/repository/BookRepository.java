package hkc.fs_book_pricing_rest.repository;

import hkc.fs_book_pricing_rest.model.Book;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends CrudRepository<Book,Integer> {

}
