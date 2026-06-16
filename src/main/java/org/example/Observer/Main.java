package org.example.Observer;

public class Main {
    static void main() {
        PortalNoticias portalNoticias = new PortalNoticias();
        Email email = new Email();

        portalNoticias.registrar(email);

        Usuario usuario = new Usuario();
        email.registrar(usuario);

        App app = new App();
        portalNoticias.registrar(app);

        app.registrar(usuario);

        portalNoticias.publicarNoticia("Defante foi preso nos EUA");


    }
}
