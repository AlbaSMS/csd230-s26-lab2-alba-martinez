package csd230.s26.lab1.controllers;

import csd230.s26.lab1.entities.CartEntity;
import csd230.s26.lab1.entities.ProductEntity;
import csd230.s26.lab1.entities.OrderEntity;
import csd230.s26.lab1.entities.PublicationEntity;
import csd230.s26.lab1.repositories.CartRepository;
import csd230.s26.lab1.repositories.ProductRepository;
import csd230.s26.lab1.repositories.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public CartController(CartRepository cartRepository, ProductRepository productRepository, OrderRepository orderRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    // 1. VIEW CART
    @GetMapping
    public String viewCart(Model model) {
        Long defaultCartId = 1L;
        CartEntity cart = cartRepository.findById(defaultCartId)
                .orElseGet(() -> {
                    CartEntity newCart = new CartEntity();
                    newCart.setId(defaultCartId);
                    return cartRepository.save(newCart);
                });
        model.addAttribute("cart", cart);
        return "cartDetails";
    }

    // 2. ADD TO CART
    @GetMapping("/add/{productId}")
    public String addToCart(@PathVariable Long productId) {
        Long defaultCartId = 1L;
        CartEntity cart = cartRepository.findById(defaultCartId).orElse(null);
        ProductEntity product = productRepository.findById(productId).orElse(null);

        if (cart != null && product != null) {
            cart.addProduct(product); // Uses the helper method from Lab 1
            cartRepository.save(cart); // Persists the link in the join table
        }
        return "redirect:/books";
    }

    // 3. REMOVE FROM CART
    @GetMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable Long productId) {
        Long defaultCartId = 1L;
        CartEntity cart = cartRepository.findById(defaultCartId).orElse(null);
        ProductEntity product = productRepository.findById(productId).orElse(null);

        if (cart != null && product != null) {
            cart.getProducts().remove(product);
            cartRepository.save(cart);
        }
        return "redirect:/cart";
    }

    // 4. CHECKOUT
    @PostMapping("/checkout")
    @Transactional
    public String checkout(Model model) {
        Long defaultCartId = 1L;

        // Retrieve cart
        CartEntity cart = cartRepository.findById(defaultCartId).orElse(null);
        if (cart == null || cart.getProducts().isEmpty()) {
            return "redirect:/cart";
        }

        // Create new order
        OrderEntity order = new OrderEntity();
        order.setOrderDate(LocalDateTime.now());
        double total = 0.0;

        // Loop through products
        for (ProductEntity product : cart.getProducts()) {
            // Add price to total
            total += product.getPrice();
            // Stock management
            if (product instanceof PublicationEntity publication) {
                if (publication.getCopies() > 0) {
                    publication.setCopies(publication.getCopies() - 1);
                }
                productRepository.save(product);
            }
            // Add product to order
            order.addProduct(product);
        }

        // Set total amount
        order.setTotalAmount(total);
        // Clear cart
        cart.getProducts().clear();
        // Persist everything
        orderRepository.save(order);
        cartRepository.save(cart);
        // Send order to view
        model.addAttribute("order", order);
        // Redirect to order details page
        return "orderDetails";
    }
}