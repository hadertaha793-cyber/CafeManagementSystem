package ma.cafe.repository

import ma.cafe.model.Categorie
import org.springframework.data.jpa.repository.JpaRepository

interface CategorieRepository : JpaRepository<Categorie, Long>
