package Task1.database.models.Service.Impl;
import Task1.database.Database;
import Task1.database.models.Medicine;
import Task1.database.models.Pharmacy;
import Task1.database.models.Service.MedicineService;

import java.util.List;
import java.util.Objects;

public class MedicineServiceImpl implements MedicineService {
    @Override
    public void saveMedicineByPharmacyId(Long pharmacyId, Medicine medicine) {
        for (Pharmacy pharmacy: Database.pharmacies) {
            if (Objects.equals(pharmacy.getId(), pharmacyId)){
                pharmacy.getMedicinesList().add(medicine);
            }
        }
    }

    @Override
    public List<Medicine> getAllMedicine(Long pharmacyId) {
        for (Pharmacy pharmacy: Database.pharmacies) {
            if (Objects.equals(pharmacy.getId(), pharmacyId)){
                return  pharmacy.getMedicinesList();
            }
        }
        return null;
    }
}
