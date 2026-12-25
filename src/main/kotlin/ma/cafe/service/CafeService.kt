package ma.cafe.service

import ma.cafe.model.*
import ma.cafe.repository.*
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
@Transactional
class CafeService(
    private val categories: CategorieRepository,
    private val boissons: BoissonRepository,
    private val commandes: CommandeRepository,
    private val lignes: LigneCommandeRepository
) {
    fun allCategories() = categories.findAll()
    fun category(id: Long) = categories.findById(id).orElseThrow { missing("Catégorie", id) }
    fun saveCategory(body: Categorie): Categorie { validateName(body.nom); return categories.save(body.apply { id = null }) }
    fun updateCategory(id: Long, body: Categorie): Categorie { val old=category(id); validateName(body.nom); old.nom=body.nom; old.description=body.description; return categories.save(old) }
    fun deleteCategory(id: Long) { categories.delete(category(id)) }

    fun allBoissons() = boissons.findAll()
    fun boisson(id: Long) = boissons.findById(id).orElseThrow { missing("Boisson", id) }
    fun boissonsByCategory(id: Long): List<Boisson> { category(id); return boissons.findByCategorieId(id) }
    fun saveBoisson(body: Boisson): Boisson { validateName(body.nom); validatePrice(body.prix); body.id=null; body.categorie=category(body.categorie?.id ?: throw bad("categorie.id obligatoire")); return boissons.save(body) }
    fun updateBoisson(id: Long, body: Boisson): Boisson { val old=boisson(id); validateName(body.nom); validatePrice(body.prix); old.nom=body.nom; old.description=body.description; old.prix=body.prix; old.categorie=category(body.categorie?.id ?: throw bad("categorie.id obligatoire")); return boissons.save(old) }
    fun deleteBoisson(id: Long) { boissons.delete(boisson(id)) }

    fun allCommandes() = commandes.findAll()
    fun commande(id: Long) = commandes.findById(id).orElseThrow { missing("Commande", id) }
    fun saveCommande(body: Commande): Commande { validateClients(body.nombreClient); body.id=null; body.lignes.clear(); return commandes.save(body) }
    fun updateCommande(id: Long, body: Commande): Commande { val old=commande(id); validateClients(body.nombreClient); old.nombreClient=body.nombreClient; old.statut=body.statut; return commandes.save(old) }
    fun deleteCommande(id: Long) { commandes.delete(commande(id)) }

    fun allLignes() = lignes.findAll()
    fun ligne(id: Long) = lignes.findById(id).orElseThrow { missing("Ligne", id) }
    fun lignesOfCommande(id: Long): List<LigneCommande> { commande(id); return lignes.findByCommandeId(id) }
    fun saveLigne(body: LigneCommande): LigneCommande {
        validateQuantity(body.quantite)
        body.id=null
        body.commande=commande(body.commande?.id ?: throw bad("commande.id obligatoire"))
        body.boisson=boisson(body.boisson?.id ?: throw bad("boisson.id obligatoire"))
        body.prixTotal=body.quantite * (body.boisson?.prix ?: 0.0)
        return lignes.save(body)
    }
    fun updateLigne(id: Long, body: LigneCommande): LigneCommande {
        val old=ligne(id); validateQuantity(body.quantite)
        old.quantite=body.quantite
        old.commande=commande(body.commande?.id ?: throw bad("commande.id obligatoire"))
        old.boisson=boisson(body.boisson?.id ?: throw bad("boisson.id obligatoire"))
        old.prixTotal=old.quantite * (old.boisson?.prix ?: 0.0)
        return lignes.save(old)
    }
    fun deleteLigne(id: Long) { lignes.delete(ligne(id)) }

    fun totalCommande(id: Long): Double = lignesOfCommande(id).sumOf { it.prixTotal }
    private fun validateName(value: String) { if (value.isBlank()) throw bad("Le nom est obligatoire") }
    private fun validatePrice(value: Double) { if (value < 0) throw bad("Le prix doit être positif ou nul") }
    private fun validateQuantity(value: Int) { if (value <= 0) throw bad("La quantité doit être supérieure à zéro") }
    private fun validateClients(value: Int) { if (value <= 0) throw bad("nombreClient doit être supérieur à zéro") }
    private fun missing(type: String, id: Long) = ResponseStatusException(HttpStatus.NOT_FOUND, "$type $id introuvable")
    private fun bad(message: String) = ResponseStatusException(HttpStatus.BAD_REQUEST, message)
}
