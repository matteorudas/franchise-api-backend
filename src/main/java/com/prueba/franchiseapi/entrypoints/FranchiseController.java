package com.prueba.franchiseapi.entrypoints;

import com.prueba.franchiseapi.application.AddBranchToFranchiseUseCase;
import com.prueba.franchiseapi.application.CreateFranchiseUseCase;
import com.prueba.franchiseapi.application.AddProductToBranchUseCase;
import com.prueba.franchiseapi.application.RemoveProductFromBranchUseCase;
import com.prueba.franchiseapi.application.GetTopStockProductUseCase;
import com.prueba.franchiseapi.domain.Product;
import com.prueba.franchiseapi.domain.Branch;
import com.prueba.franchiseapi.domain.Franchise;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/franchise")
public class FranchiseController {

    private final CreateFranchiseUseCase createFranchiseUseCase;
    private final AddBranchToFranchiseUseCase addBranchToFranchiseUseCase;
    private final AddProductToBranchUseCase addProductToBranchUseCase;
    private final RemoveProductFromBranchUseCase removeProductFromBranchUseCase;
    private final GetTopStockProductUseCase getTopStockProductUseCase;

    public FranchiseController(CreateFranchiseUseCase createFranchiseUseCase,
            AddBranchToFranchiseUseCase addBranchToFranchiseUseCase,
            AddProductToBranchUseCase addProductToBranchUseCase,
            RemoveProductFromBranchUseCase removeProductFromBranchUseCase,
            GetTopStockProductUseCase getTopStockProductUseCase) {
        this.createFranchiseUseCase = createFranchiseUseCase;
        this.addBranchToFranchiseUseCase = addBranchToFranchiseUseCase;
        this.addProductToBranchUseCase = addProductToBranchUseCase;
        this.removeProductFromBranchUseCase = removeProductFromBranchUseCase;
        this.getTopStockProductUseCase = getTopStockProductUseCase;
    }

    @PostMapping
    public Mono<Franchise> createFranchise(@RequestBody Franchise franchise) {
        return createFranchiseUseCase.execute(franchise);
    }

    @PostMapping("/{franchiseId}/branch")
    public Mono<Franchise> addBranch(
            @PathVariable String franchiseId,
            @RequestBody Branch branch) {
        return addBranchToFranchiseUseCase.execute(franchiseId, branch);
    }

    @PostMapping("/{franchiseId}/branch/{branchName}/product")
    public Mono<Franchise> addProduct(
            @PathVariable String franchiseId,
            @PathVariable String branchName,
            @RequestBody Product product) {
        return addProductToBranchUseCase.execute(franchiseId, branchName, product);
    }

    @DeleteMapping("/{franchiseId}/branch/{branchName}/product/{productName}")
    public Mono<Franchise> removeProduct(
            @PathVariable String franchiseId,
            @PathVariable String branchName,
            @PathVariable String productName) {
        return removeProductFromBranchUseCase.execute(franchiseId, branchName, productName);
    }

    @GetMapping("/{franchiseId}/top-stock")
    public Mono<String> getTopStockProduct(@PathVariable String franchiseId) {
        return getTopStockProductUseCase.execute(franchiseId);
    }
}
