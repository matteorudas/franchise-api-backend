package franchise_api.application;

import com.prueba.franchiseapi.application.AddBranchToFranchiseUseCase;
import com.prueba.franchiseapi.domain.Branch;
import com.prueba.franchiseapi.domain.Franchise;
import com.prueba.franchiseapi.infrastructure.repository.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.any;

class AddBranchToFranchiseUseCaseTest {

    @Test
    void shouldAddBranchToFranchise() {

        // Mock
        FranchiseRepository repository = Mockito.mock(FranchiseRepository.class);
        AddBranchToFranchiseUseCase useCase = new AddBranchToFranchiseUseCase(repository);

        Franchise franchise = new Franchise();
        franchise.setId("1");
        franchise.setName("Test");
        franchise.setBranches(new ArrayList<>());

        Branch branch = new Branch();
        branch.setName("Sucursal Test");

        Mockito.when(repository.findById("1"))
                .thenReturn(Mono.just(franchise));

        Mockito.when(repository.save(any()))
                .thenReturn(Mono.just(franchise));

        // Test
        Mono<Franchise> result = useCase.execute("1", branch);

        StepVerifier.create(result)
                .expectNextMatches(f -> f.getBranches().size() == 1)
                .verifyComplete();
    }
}