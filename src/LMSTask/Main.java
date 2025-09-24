package LMSTask;

import LMSTask.DataBase.GenerateId;
import LMSTask.models.Book;
import LMSTask.models.Library;
import LMSTask.models.Reader;
import LMSTask.service.BookService;
import LMSTask.service.Genders;
import LMSTask.service.LibraryService;
import LMSTask.service.ReaderService;
import LMSTask.service.serviceImpl.BookServiceImpl;
import LMSTask.service.serviceImpl.LibraryServiceImpl;
import LMSTask.service.serviceImpl.ReaderServiceIMpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner scannerForString = new Scanner(System.in);
        Scanner scannerForInt = new Scanner(System.in);
        LibraryService libraryService = new LibraryServiceImpl();
        BookService bookService = new BookServiceImpl();
        ReaderService readerService = new ReaderServiceIMpl();
        while (true) {
            System.out.println("""
                     Choose command:
                     1.Save
                     2.Read All
                     3.Get by id
                     4.Update
                     5.Delete
                     6.Save book
                     7.Get All Books
                     8.Get Book By Library Id
                     9.Clear Book By Library Id
                     10.Save Reader
                     11.Get All Readers
                     12.Get Reader By Id
                     13.Update Reader
                    """);
            int command1 = new Scanner(System.in).nextInt();
            switch (command1) {
                case 1:
                    System.out.println("Save Library");
                    Library library = new Library();
                    System.out.println("Write id :");
                    library.setId(scannerForInt.nextLong());
                    System.out.println("Write name : ");
                    library.setName(new Scanner(System.in).nextLine());
                    System.out.println("Write address : ");
                    library.setAddress(new Scanner(System.in).nextLine());
                    libraryService.saveLibrary(library);
                    break;
                case 2:
                    System.out.println("Get All LIBRARY");
                    System.out.println(libraryService.getAllLibraries());
                    break;
                case 3:
                    System.out.println("Get Library By Id");
                    System.out.println("Enter Id : ");
                    System.out.println(libraryService.getLibraryById(scannerForInt.nextLong()));
                    break;
                case 4:
                    System.out.println("Update Library");
                    Library library1 = new Library();
                    System.out.println("Enter Id to update :");
                    Long idLib3 = new Scanner(System.in).nextLong();
                    scannerForString.nextLine();
                    System.out.println(" Write name ; ");
                    scannerForString.nextLine();
                    System.out.println("Write address");
                    scannerForString.nextLine();
                    libraryService.updateLibrary(idLib3, library1);
                    break;
                case 5:
                    System.out.println(" Delet : ");
                    System.out.println("Enter Id ;");
                    libraryService.deleteLibrary(scannerForInt.nextLong());
                    break;
                case 6:
                    System.out.println("Save book");
                    // save book  by libraryId
                    Book book = new Book();
                    System.out.println("Write library Id :  ");
                    long idLib = scannerForInt.nextLong();
                    System.out.println("Write name :   ");
                    book.setName(scannerForString.nextLine());
                    System.out.println("Write author:    ");
                    book.setAutor(scannerForString.nextLine());
                    bookService.saveBook(idLib, book);
                    break;
                case 7:
                    System.out.println("Get All Books by Library Id");
                    System.out.println("Enter library id:");
                    Long libraryId = scannerForInt.nextLong();
                    System.out.println(bookService.getAllBooks(libraryId));
                    break;
                case 8:
                    System.out.println("Get Book by Library ID");
                    System.out.println("Enter id Library: ");
                    Long idL = new Scanner(System.in).nextLong();
                    System.out.println("Enter id Book: ");
                    Long idB = new Scanner(System.in).nextLong();
                    bookService.getBookById(idL, idB);
                    break;
                case 9:
                    System.out.println("Clear books");
                    System.out.println("Enter id Library to clear book");
                    long idL2 = new Scanner(System.in).nextLong();
                    bookService.clearBooksByLibraryId(idL2);
                    break;
                case 10:
                    Reader reader = new Reader();
                    System.out.println("Save Reader");
                    reader.setId(GenerateId.genReaderyId());
                    System.out.println("Write name: ");
                    reader.setFullName(scannerForString.nextLine());
                    System.out.println("Write email :");
                    reader.setEmail(scannerForString.nextLine());
                    System.out.println(" Write phone");
                    reader.setPhoneNumber(new Scanner(System.in).nextInt());
                    System.out.println("Enter gender(Male/FEMALE):");
                    String gender = new Scanner(System.in).nextLine();
                    reader.setGender(Genders.valueOf(gender));
                    readerService.saveReader(reader);
                    break;
                case 11:
                    System.out.println("Get All Reader");
                    System.out.println(readerService.getAllReaders());
                    break;
                case 12:
                    System.out.println("Get Reader by id");
                    System.out.println("Enter id Reader: ");
                    Long idR = new Scanner(System.in).nextLong();
                    System.out.println(readerService.getReaderById(idR));
                    break;
                case 13:
                    Reader reader1 = new Reader();
                    System.out.println("update Reader");
                    System.out.println("Enter id Reader: ");
                    Long idR1 = new Scanner(System.in).nextLong();
                    System.out.println("Update only full name");
                    String name = new Scanner(System.in).nextLine();
                    reader1.setFullName(name);
                    System.out.println(readerService.updateReader(idR1, reader1));
                    break;
            }

        }
    }
}