package org.portfolio.jacob_coffin_portfolio.services;

import org.portfolio.jacob_coffin_portfolio.entities.Patron;
import org.portfolio.jacob_coffin_portfolio.repositories.PatronRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatronService {

    @Autowired
    private PatronRepository patronRepository;

    public Patron insert(Patron patron) {
        return patronRepository.save(patron);
    }

    public List<Patron> getAll() {
        return patronRepository.findAll();
    }
}
