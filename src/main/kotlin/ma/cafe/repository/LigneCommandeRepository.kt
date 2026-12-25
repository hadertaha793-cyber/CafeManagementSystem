package ma.cafe.repository

import ma.cafe.model.LigneCommande
import org.springframework.data.jpa.repository.JpaRepository

interface LigneCommandeRepository : JpaRepository<LigneCommande, Long> {
    fun findByCommandeId(commandeId: Long): List<LigneCommande>
}
