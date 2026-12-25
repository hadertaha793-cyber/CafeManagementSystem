package ma.cafe.repository

import ma.cafe.model.Boisson
import org.springframework.data.jpa.repository.JpaRepository

interface BoissonRepository : JpaRepository<Boisson, Long> {
    fun findByCategorieId(categorieId: Long): List<Boisson>
}
