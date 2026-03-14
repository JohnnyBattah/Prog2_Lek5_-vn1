import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;

void main(){
    List<Person> personLista = new ArrayList<>();
    personLista.add(new Person("Alice", 1995));
    personLista.add(new Person("Bob", 1982));
    personLista.add(new Person("Charlie", 2005));

    IO.println("Lista efter tilläg: " + personLista);

    for (Person p : personLista){
        if (p.getNamn().equals("Bob")) {
            p.setNamn("Bobby");
            break;
        }
        IO.println("Efter ändring: " + personLista);
    }

    // 1. Skapa Iterator för personlista
    Iterator<Person> it = personLista.iterator();

    // 2. Så länge det finns ett nästa element i listan...
    while (it.hasNext()) {
        Person p = it.next(); // Hämta nästa person

        // 3. Kontrollera om det är Charlie vi har hittat
        if (p.getNamn().equals("Charlie")) {
            // Ta bort personen på ett säkert sätt via Iterator
            it.remove();
            IO.println("Tog bort Charlie ur registret");
        }
    }

    IO.println("Efter borttagning: " + personLista);

    Collections.sort(personLista);

    IO.println("---Den slutgiltiga Registret---");
    for(Person p:personLista){
        IO.println("- " + p);
    }

    // Hämtar ett visst element och tar bort det från listan
    Person p = personLista.get(1);
    personLista.remove(p);
    IO.println("Efter ännu en borttagning: " + personLista);

    personLista.remove(0);
    IO.println("Efter ännu en borttagning: " + personLista);
}