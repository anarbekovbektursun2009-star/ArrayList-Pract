package LMSTask.service.serviceImpl;

import LMSTask.DataBase.DataBase;
import LMSTask.models.Library;
import LMSTask.service.LibraryService;

import java.util.List;
import java.util.Objects;

public class LibraryServiceImpl implements LibraryService {

    @Override
    public List<Library> saveLibrary(Library library) {
        DataBase.libraries.add(library);
        return null;
    }

    @Override
    public List<Library> getAllLibraries() {
        return DataBase.libraries;
    }

    @Override
    public Library getLibraryById(Long id) {
        try {
            for (Library library : DataBase.libraries) {
                if (Objects.equals(library.getId(), id)) {
                    return library;
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public Library updateLibrary(Long id, Library library) {
        try {
            Library oldLibrary = getLibraryById(id);
            oldLibrary.setName(library.getName());
            if (oldLibrary.getId().equals(id)) {
                throw new RuntimeException("Такой библиотеки нет!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String deleteLibrary(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new RuntimeException("Id null bolo albait je id ters san bolo albait");
            }
            Library deleteLibrary = getLibraryById(id);
            DataBase.libraries.remove(deleteLibrary);
            System.out.println("Library success deleted!");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
