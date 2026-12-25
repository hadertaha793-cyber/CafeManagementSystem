package ma.cafe.model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "categories")
class Categorie(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    @Column(nullable = false)
    var nom: String = "",
    var description: String = "",
    @OneToMany(mappedBy = "categorie")
    @JsonIgnore
    var boissons: MutableList<Boisson> = mutableListOf()
)
