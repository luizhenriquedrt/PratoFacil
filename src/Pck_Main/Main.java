package Pck_Main;

import PckControl.ControlCargo;
import Pck_View.TelaLogin;
import Pck_View.TelaPrimeiroGerente;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args){

        ControlCargo oCargo = new ControlCargo();
        if(oCargo.validarGerente()){
            new TelaLogin().setVisible(true);
        } else {
            new TelaPrimeiroGerente().setVisible(true);
        }

    }

}