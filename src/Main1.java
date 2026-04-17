import esempio.Volontario;

import java.util.List;

public class Main1
{
    static void main() {
        DbSfita db = new DbSfita("hospital");
        List<Patient> tutti = Patient.convertRows(db.read("SELECT * FROM patients"));
        //continuare con richiesta
    }
}
