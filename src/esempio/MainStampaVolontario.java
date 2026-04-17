package esempio;

import java.util.List;

public class MainStampaVolontario
{
    static void main() {
        DbSfita db = new DbSfita("volontarizzatore");
        List<Volontario> tutti = Volontario.convertRows(db.read("SELECT * FROM volontario"));

        //ora li stampo tutti
        for(Volontario v : tutti)
            System.out.println(v);
    }
}
