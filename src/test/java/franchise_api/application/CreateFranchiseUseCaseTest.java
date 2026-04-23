package franchise_api.application;

import com.prueba.franchiseapi.application.CreateFranchiseUseCase;
import com.prueba.franchiseapi.domain.Franchise;
import com.prueba.franchiseapi.infrastructure.repository.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;

class CreateFranchiseUseCaseTest {

    @Test
    void shouldCreateFranchise() {

        // Mock
        FranchiseRepository repository = Mockito.mock(FranchiseRepository.class);
        CreateFranchiseUseCase useCase = new CreateFranchiseUseCase(repository);

        Franchise franchise = new Franchise();
        franchise.setName("Franquicia Test");

        Mockito.when(repository.save(any()))
                .thenReturn(Mono.just(franchise));

        // Test
        Mono<Franchise> result = useCase.execute(franchise);

        StepVerifier.create(result)
                .expectNextMatches(f -> f.getName().equals("Franquicia Test"))
                .verifyComplete();
    }
}