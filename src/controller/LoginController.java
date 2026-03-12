package controller;

public class LoginController {

    public boolean validarLogin(String usuario, String senha) {

        if(usuario.equals("admin") && senha.equals("123")) {
            return true;
        } else {
            return false;
        }

    }

}