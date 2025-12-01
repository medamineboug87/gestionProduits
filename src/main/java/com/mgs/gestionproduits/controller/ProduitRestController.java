package com.mgs.gestionproduits.controller;

import com.mgs.gestionproduits.entity.Produit;
import com.mgs.gestionproduits.repository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@AllArgsConstructor
@RestController
@RequestMapping("/products")
@CrossOrigin("*")
public class ProduitRestController {
    //@Autowired
    private ProduitRepository produitRepository;

    @GetMapping("/all")
    public List<Produit> findProducts() {
        System.out.println("saveeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
        return produitRepository.findAll();

    }
    @GetMapping("/{id}")
    public Produit getProduct(@PathVariable int id) {
        return produitRepository.findById(id).get();
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable int id) {
        produitRepository.deleteById(id);
    }
    @PostMapping("/save")
    public void save(@RequestBody Produit produit) {
        System.out.println("saveeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
            produitRepository.save(produit);

    }
   @PostMapping("/add")
    public void add(@RequestBody Produit produit) {
        System.out.println("saveeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
        produitRepository.save(produit);

    }
    @PutMapping("/update")
    public Produit update(@RequestBody Produit produit) {
        produitRepository.save(produit);
        return produit;
    }

}
