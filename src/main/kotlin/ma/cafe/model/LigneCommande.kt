package ma.cafe.model

import jakarta.persistence.*

@Entity
@Table(name = "lignes_commande")
class LigneCommande(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    @Column(nullable = false)
    var quantite: Int = 1,
    @Column(nullable = false)
    var prixTotal: Double = 0.0,
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "commande_id", nullable = false)
    var commande: Commande? = null,
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "boisson_id", nullable = false)
    var boisson: Boisson? = null
)
