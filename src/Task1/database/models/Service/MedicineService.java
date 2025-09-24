package Task1.database.models.Service;

import Task1.database.models.Medicine;

import java.util.List;

public interface MedicineService {
    void saveMedicineByPharmacyId(Long pharmacyId, Medicine medicine);
    List<Medicine> getAllMedicine(Long pharmacyId);
}
