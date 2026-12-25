package ma.cafe.model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "boissons")
class Boisson(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    @Column(nullable = false)
    var nom: String = "",
    var description: String = "",
    @Column(nullable = false)
    var prix: Double = 0.0,
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id", nullable = false)
    var categorie: Categorie? = null,
    @OneToMany(mappedBy = "boisson")
    @JsonIgnore
    var lignes: MutableList<LigneCommande> = mutableListOf()
)
