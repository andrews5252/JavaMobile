
package hu.portfolio.javamobile.ui;

import com.codename1.ui.Button;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;
import hu.portfolio.javamobile.service.UdvozloService;

public class FoKepernyo extends Form {

    public FoKepernyo() {
        super("JavaMobile v1.0", BoxLayout.y());

        UdvozloService service = new UdvozloService();
        Label uzenetCimke = new Label("");
        Button gomb = new Button("Indítás");

        gomb.addActionListener(e -> {
            uzenetCimke.setText(service.getUdvozlet().getSzoveg());
            revalidate();
        });

        addAll(gomb, uzenetCimke);
    }
}
