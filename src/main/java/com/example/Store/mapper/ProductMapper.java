package com.example.Store.mapper;

import com.example.Store.DTO.ProductDTO;
import com.example.Store.DTO.ProductDTOUptade;
import com.example.Store.domain.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class ProductMapper {

   public static final ProductMapper productMapper = Mappers.getMapper(ProductMapper.class);

   public abstract Product toProduct (ProductDTO productDTO);

   public abstract List<Product> toListProduct (List<ProductDTO> productDTO);

   public abstract Product updateProductFromDTO (ProductDTOUptade productDTO, @MappingTarget Product product);



}
