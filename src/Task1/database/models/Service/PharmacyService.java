package Task1.database.models.Service;

import Task1.database.models.Pharmacy;

import java.util.List;

public interface PharmacyService {
    void savePharmacy(Pharmacy pharmacy);

    List<Pharmacy> getAllPharmacyes();

    Pharmacy getbID(Long id);

    void updatePharmacybyID(Long id, Pharmacy newPharmacy);

    void deletePharmasybyID(Long id);

    }
