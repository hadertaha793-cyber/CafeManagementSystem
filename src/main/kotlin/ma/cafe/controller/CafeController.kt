package ma.cafe.controller

import ma.cafe.model.*
import ma.cafe.service.CafeService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api")
class CafeController(private val service: CafeService) {
    @GetMapping("/categories") fun categories() = service.allCategories()
    @GetMapping("/categories/{id}") fun category(@PathVariable id: Long) = service.category(id)
    @PostMapping("/categories") fun createCategory(@RequestBody body: Categorie) = service.saveCategory(body)
    @PutMapping("/categories/{id}") fun updateCategory(@PathVariable id: Long, @RequestBody body: Categorie) = service.updateCategory(id, body)
    @DeleteMapping("/categories/{id}") fun deleteCategory(@PathVariable id: Long) { service.deleteCategory(id) }

    @GetMapping("/boissons") fun boissons() = service.allBoissons()
    @GetMapping("/boissons/{id}") fun boisson(@PathVariable id: Long) = service.boisson(id)
    @GetMapping("/categories/{id}/boissons") fun boissonsByCategory(@PathVariable id: Long) = service.boissonsByCategory(id)
    @PostMapping("/boissons") fun createBoisson(@RequestBody body: Boisson) = service.saveBoisson(body)
    @PutMapping("/boissons/{id}") fun updateBoisson(@PathVariable id: Long, @RequestBody body: Boisson) = service.updateBoisson(id, body)
    @DeleteMapping("/boissons/{id}") fun deleteBoisson(@PathVariable id: Long) { service.deleteBoisson(id) }

    @GetMapping("/commandes") fun commandes() = service.allCommandes()
    @GetMapping("/commandes/{id}") fun commande(@PathVariable id: Long) = service.commande(id)
    @GetMapping("/commandes/{id}/total") fun total(@PathVariable id: Long) = mapOf("commandeId" to id, "prixTotal" to service.totalCommande(id))
    @PostMapping("/commandes") fun createCommande(@RequestBody body: Commande) = service.saveCommande(body)
    @PutMapping("/commandes/{id}") fun updateCommande(@PathVariable id: Long, @RequestBody body: Commande) = service.updateCommande(id, body)
    @DeleteMapping("/commandes/{id}") fun deleteCommande(@PathVariable id: Long) { service.deleteCommande(id) }

    @GetMapping("/lignes-commandes") fun lignes() = service.allLignes()
    @GetMapping("/lignes-commandes/{id}") fun ligne(@PathVariable id: Long) = service.ligne(id)
    @GetMapping("/commandes/{id}/lignes") fun lignesOfCommande(@PathVariable id: Long) = service.lignesOfCommande(id)
    @PostMapping("/lignes-commandes") fun createLigne(@RequestBody body: LigneCommande) = service.saveLigne(body)
    @PutMapping("/lignes-commandes/{id}") fun updateLigne(@PathVariable id: Long, @RequestBody body: LigneCommande) = service.updateLigne(id, body)
    @DeleteMapping("/lignes-commandes/{id}") fun deleteLigne(@PathVariable id: Long) { service.deleteLigne(id) }
}
