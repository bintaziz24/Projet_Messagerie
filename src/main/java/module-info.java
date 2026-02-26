module sn.projet_messagerie {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;


    opens sn.projet_messagerie to javafx.fxml;
    opens sn.projet_messagerie.entity to org.hibernate.orm.core;

    exports sn.projet_messagerie;
    exports sn.projet_messagerie.server;
    opens sn.projet_messagerie.server to javafx.fxml;
}