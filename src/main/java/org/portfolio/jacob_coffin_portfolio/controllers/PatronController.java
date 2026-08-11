package org.portfolio.jacob_coffin_portfolio.controllers;

import org.portfolio.jacob_coffin_portfolio.entities.Patron;
import org.portfolio.jacob_coffin_portfolio.services.PatronService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PatronController {

    @Autowired
    private PatronService patronService;

    @PostMapping("/contact")
    public ResponseEntity<Patron> insert(@RequestBody Patron patron) {
        patron = this.patronService.insert(patron);
        if(patron != null) return new ResponseEntity<>(patron, HttpStatus.CREATED);
        else return new ResponseEntity<>(new Patron(), HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/patrons")
    public ResponseEntity<List<Patron>> getAll() {
        List<Patron> patrons = this.patronService.getAll();
        return new ResponseEntity<>(patrons, HttpStatus.OK);
    }

}
