package Task1.database.models.Service.Impl;

import Task1.database.models.Pharmacy;
import Task1.database.models.Service.PharmacyService;
import Task1.database.Database;

import java.util.List;

public class PharmacyServiceImpl implements PharmacyService {
    @Override
    public void savePharmacy(Pharmacy pharmacy) {
        Database.pharmacies.add(pharmacy);
    }

    @Override
    public List<Pharmacy> getAllPharmacyes() {
        return Database.pharmacies;
    }

    @Override
    public Pharmacy getbID(Long id) {
        try {
            for (Pharmacy pharmacy : Database.pharmacies) {
                if (pharmacy.getId() == id) {
                    return pharmacy;
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void updatePharmacybyID(Long id, Pharmacy newPharmacy) {
        try {
            Pharmacy oldPharmacy = getbID(id);
            oldPharmacy.setName(newPharmacy.getName());
            if (oldPharmacy.getAddres().equals(newPharmacy.getAddres())) {
                throw new RuntimeException("eski address jany addreske barabar bolo albayt");
            } else {
                oldPharmacy.setAddres(newPharmacy.getAddres());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deletePharmasybyID(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new RuntimeException("Id null bolo albait je id ters san bolo albait");
            }
            Pharmacy deletePharmacy = getbID(id);
            Database.pharmacies.remove(deletePharmacy);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
