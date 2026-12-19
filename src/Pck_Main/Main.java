package Pck_Main;

import PckControl.ControlCargo;
import Pck_View.TelaLogin;
import Pck_View.TelaPrimeiroGerente;

import com.formdev.flatlaf.intellijthemes.FlatArcDarkOrangeIJTheme;

public class Main {

    public static void main(String[] args){

        ControlCargo oCargo = new ControlCargo();
        if(oCargo.validarGerente()){
            FlatArcDarkOrangeIJTheme.setup();
            new TelaLogin().setVisible(true);
        } else {
            FlatArcDarkOrangeIJTheme.setup();
            new TelaPrimeiroGerente().setVisible(true);
        }

    }

}