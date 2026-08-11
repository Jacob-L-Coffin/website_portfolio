package org.portfolio.jacob_coffin_portfolio.repositories;

import org.portfolio.jacob_coffin_portfolio.entities.Patron;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatronRepository extends JpaRepository<Patron, Long> {


}
