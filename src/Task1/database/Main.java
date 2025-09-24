package Task1.database;

import Task1.database.models.Medicine;
import Task1.database.models.Service.Impl.MedicineServiceImpl;
import Task1.database.models.Service.Impl.PharmacyServiceImpl;
import Task1.database.models.Pharmacy;
import Task1.database.models.Service.MedicineService;
import Task1.database.models.Service.PharmacyService;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PharmacyService pharmacyService = new PharmacyServiceImpl();
        pharmacyService.savePharmacy(new Pharmacy(GenerateID.genPharmacyId(),"Neman","Vostok5"));
        pharmacyService.savePharmacy(new Pharmacy(GenerateID.genPharmacyId(),"Bimed","Chui115"));
        System.out.println(pharmacyService.getAllPharmacyes());


        MedicineService medicineService = new MedicineServiceImpl();
        System.out.println("Save medicine");
        medicineService.saveMedicineByPharmacyId(1L,new Medicine(GenerateID.genMedicineId(),"Mukaltin",30,"ot kashlya",
                LocalDate.of(2026,5,5)));
        System.out.println(pharmacyService.getAllPharmacyes());


    }
}