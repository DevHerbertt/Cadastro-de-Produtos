package com.example.Store.controller;

import com.example.Store.DTO.ProductDTO;
import com.example.Store.DTO.ProductDTOUptade;
import com.example.Store.domain.Product;
import com.example.Store.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


    @RestController
    @RequestMapping("/products")
    public class ProductController {

        @Autowired
        private ProductService productService;

        // Buscar todos os produtos
        @GetMapping
        public ResponseEntity<List<Product>> getAllProducts() {
            List<Product> products = productService.findProcucts();
            return new ResponseEntity<>(products, HttpStatus.OK);
        }

        // Buscar produto por ID
        @GetMapping("/{id}")
        public ResponseEntity<Product> getProductById(@PathVariable Long id) {
            Product product = productService.findById(id);
            return new ResponseEntity<>(product, HttpStatus.OK);
        }

        // Buscar produto por nome
        @GetMapping("/name/{name}")
        public ResponseEntity<List<Product>> getProductByName(@PathVariable String name) {
            List<Product> products = productService.findByName(name);
            if (products != null) {
                return new ResponseEntity<>(products, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Caso não encontre o produto
            }
        }

        // Registrar um novo produto
        @PostMapping
        public ResponseEntity<Product> registerProduct(@RequestBody ProductDTO productDTO) {
            Product registeredProduct = productService.register(productDTO);
            return new ResponseEntity<>(registeredProduct, HttpStatus.CREATED);
        }

        // Registrar múltiplos produtos
        @PostMapping("/bulk")
        public ResponseEntity<List<Product>> registerMultipleProducts(@RequestBody List<ProductDTO> productDTOs) {
            List<Product> products = productService.registerMoreThanOneProduct(productDTOs);
            return new ResponseEntity<>(products, HttpStatus.CREATED);
        }

        // Atualizar um produto
        @PutMapping
        public ResponseEntity<Void> updateProduct(@RequestBody ProductDTOUptade productDTOUptade) {
            productService.atualizationProduct(productDTOUptade);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        @DeleteMapping(path = "/{id}")
        public void deleteProduct(@PathVariable long id){
            productService.delete(id);
        }
    }


