package ra.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.demo.dto.ProductResponseDTO;
import ra.demo.entity.ProductEntity;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    // API lấy thông tin sản phẩm theo ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductDetail(@PathVariable Long id) {
        ProductEntity productEntity = new ProductEntity(
                id,
                "Laptop Gaming X",
                "SKU-12345",
                15000000.0, // importPrice (Giá nhập - Nhạy cảm)
                18999000.0, // sellPrice (Giá bán)
                10          // stockQuantity
        );

        // Map dữ liệu từ Entity sang DTO
        ProductResponseDTO responseDTO = new ProductResponseDTO(
                productEntity.getId(),
                productEntity.getName(),
                productEntity.getSellPrice()
        );

        return ResponseEntity.ok(responseDTO);
    }
}