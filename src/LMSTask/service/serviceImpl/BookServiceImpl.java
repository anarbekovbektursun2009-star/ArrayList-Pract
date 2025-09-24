package LMSTask.service.serviceImpl;

import LMSTask.models.Book;
import LMSTask.DataBase.DataBase;
import LMSTask.models.Library;
import LMSTask.service.BookService;

import java.util.List;
import java.util.Objects;

public class BookServiceImpl implements BookService {
    @Override
    public void saveBook(Long libraryId, Book book) {
        for (Library library : DataBase.libraries) {
            if (library.getId().equals(libraryId)) {
                library.getBooks().add(book);
            }
        }
    }

    @Override
    public List<Book> getAllBooks(Long libraryId) {
        for(Library library : DataBase.libraries){
            if(Objects.equals(library.getId(), libraryId)){
                return library.getBooks();
            }
        }
        return null;
    }

    @Override
    public Book getBookById(Long libraryId, Long bookId) {
        for(Library library : DataBase.libraries){
            if(library.getId().equals(libraryId)){
                for (Book book : library.getBooks()) {
                    return book;
                }
            }
        }
        return null;
    }

    @Override
    public String deleteBook(Long libraryId, Long bookId) {
        try {
            if (libraryId == null || libraryId <= 0) {
                throw new RuntimeException("mindai kitep jok ");
            }
            Book  deleteBook = getBookById(libraryId, bookId);
            DataBase.libraries.remove(getAllBooks(libraryId));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        return null ;
    }

    @Override
    public void clearBooksByLibraryId(Long libraryId) {
        for (Library library : DataBase.libraries) {
            if (library.getId().equals(libraryId)) {
                library.getBooks().clear();
                return;
            }
            throw new RuntimeException("Такой библиотеки нет!");
        }
    }

}

