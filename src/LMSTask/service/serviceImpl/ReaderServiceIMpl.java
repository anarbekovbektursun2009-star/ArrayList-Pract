package LMSTask.service.serviceImpl;

import LMSTask.DataBase.DataBase;
import LMSTask.models.Reader;
import LMSTask.service.ReaderService;

import java.util.List;

public class ReaderServiceIMpl implements ReaderService {
    @Override
    public void saveReader(Reader reader) {
        DataBase.readers.add(reader);
    }

    @Override
    public List<Reader> getAllReaders() {
        return DataBase.readers;
    }

    @Override
    public Reader getReaderById(Long id) {
        try {
            for (Reader reader : DataBase.readers) {
                if (reader.getId() == id) {
                    return reader;
                } else {
                    throw new NullPointerException("Not found!");
                }
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }


    @Override
    public Reader updateReader(Long id, Reader reader) {
        try {
            Reader reader1 = getReaderById(id);
            if (!reader1.getId().equals(id)) {
                throw new RuntimeException("Такого читателя нет! ");
            } else {
                reader1.setFullName(reader.getFullName());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }


}
