package ma.cafe.repository

import ma.cafe.model.Commande
import org.springframework.data.jpa.repository.JpaRepository

interface CommandeRepository : JpaRepository<Commande, Long>
