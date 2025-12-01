package com.mgs.gestionproduits.repository;


import com.mgs.gestionproduits.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
    public List<Produit> findByNomContains(String nomProduit);

   // @Query("select p from Produit p where p.nom like %:x%")
    //public List
}
