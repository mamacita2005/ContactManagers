public class Main {
    public static void main(String[] args) {

        ContactsManager myContactsManager = new ContactsManager();

        // Contact 1
        Contact c1 = new Contact();
        c1.name = "Ami";
        c1.phoneNumber = "0700000001";
        myContactsManager.addContact(c1);

        // Contact 2
        Contact c2 = new Contact();
        c2.name = "Mous";
        c2.phoneNumber = "0700000002";
        myContactsManager.addContact(c2);

        // Contact 3
        Contact c3 = new Contact();
        c3.name = "Rahima";
        c3.phoneNumber = "0700000003";
        myContactsManager.addContact(c3);

        // Contact 4
        Contact c4 = new Contact();
        c4.name = "Kady";
        c4.phoneNumber = "0700000004";
        myContactsManager.addContact(c4);

        // Contact 5
        Contact c5 = new Contact();
        c5.name = "Ali";
        c5.phoneNumber = "0700000005";
        myContactsManager.addContact(c5);

        // Recherche
        Contact result = myContactsManager.searchContact("Rahima");

        if (result != null) {
            System.out.println("Numéro : " + result.phoneNumber);
        } else {
            System.out.println("Contact non trouvé");
        }
    }
}