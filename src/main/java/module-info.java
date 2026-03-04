module sn.projet_messagerie {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.hibernate.orm.core;
    requires java.desktop;


    opens sn.projet_messagerie to javafx.fxml;
    exports sn.projet_messagerie;
}