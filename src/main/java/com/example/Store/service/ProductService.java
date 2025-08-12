package com.example.Store.service;

import com.example.Store.DTO.ProductDTO;
import com.example.Store.DTO.ProductDTOUptade;
import com.example.Store.domain.Product;
import com.example.Store.mapper.ProductMapper;
import com.example.Store.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductRepository repository;

    public List<Product> findProcucts(){
        return repository.findAll();
    }
    public Product findById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,"Product not find"));
    }


    public List<Product> findByName(String name){
        return repository.findByName(name);
    }

    public Product register(ProductDTO productDTO){
        Product product = productMapper.toProduct(productDTO);
        List<Product> existingProduct = findByName(product.getName());
        
        if (product.getQuantity() == null) {
            product.setQuantity(1L);  // Valor padrão se quantity for nulo
        }
        if (existingProduct != null && !existingProduct.isEmpty()){
            Product firstProduct = existingProduct.get(0);  // Pega o primeiro produto encontrado
            firstProduct.setQuantity(firstProduct.getQuantity() + product.getQuantity());  // Soma a quantidade ao existente
            return repository.save(firstProduct);

        }else {
            product.setQuantity(1L);
        }
        return repository.save(product);
    }
    public List<Product> registerMoreThanOneProduct(List<ProductDTO> productDTO){
        List<Product> products = productMapper.toListProduct(productDTO);

        products.forEach(product -> {
            List<Product> existingProducts = findByName(product.getName());
            if (existingProducts != null && !existingProducts.isEmpty()) {
                Product existingProduct = existingProducts.get(0);  // Considerando que 'findByName' retorna uma lista
                existingProduct.setQuantity(existingProduct.getQuantity() + 1); // Atualiza a quantidade do produto existente
                product.setQuantity(existingProduct.getQuantity()); // Atualiza a quantidade do produto atual com a do existente
            } else {
                product.setQuantity(1L); // Se não encontrar, define a quantidade como 1
            }
        });

        return repository.saveAll(products);
    }

    public void atualizationProduct(ProductDTOUptade productDTO){
        Product productId = findById(productDTO.getId()); // Product of DTO with ID
        Product product = productMapper.updateProductFromDTO(productDTO,productId); // ProductDTO passed from true Product
        repository.save(product);
    }

    public void delete(Long id){
        findById(id);
        repository.deleteById(id);
    }

}
