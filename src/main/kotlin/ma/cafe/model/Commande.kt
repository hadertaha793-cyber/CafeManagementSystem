package ma.cafe.model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "commandes")
class Commande(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    @Column(nullable = false)
    var nombreClient: Int = 1,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var statut: StatutCommande = StatutCommande.EN_ATTENTE,
    @Column(nullable = false)
    var date: LocalDateTime = LocalDateTime.now(),
    @OneToMany(mappedBy = "commande", cascade = [CascadeType.ALL], orphanRemoval = true)
    @JsonIgnore
    var lignes: MutableList<LigneCommande> = mutableListOf()
)
