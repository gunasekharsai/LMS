package service;

import domain.Patron;

import java.util.HashMap;
import java.util.Map;


public class PatronService {
    private Map<String, Patron> patrons = new HashMap<>();

    public void addPatron(Patron patron) { patrons.put(patron.getId(), patron); }
    public void updatePatron(Patron patron) { patrons.put(patron.getId(), patron); }
    public Patron getPatron(String id) { return patrons.get(id); }
}
