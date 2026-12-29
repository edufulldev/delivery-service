package edu.fulldev.delivery.infrastructure.client.viacep;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

@ApplicationScoped
public class ViaCepService {

    private static final Logger LOG =
            Logger.getLogger(ViaCepService.class);

    @Inject
    @RestClient
    ViaCepClient client;

    @Retry(maxRetries = 2, delay = 1000)
    @Timeout(6000)
    @CircuitBreaker(
            requestVolumeThreshold = 4,
            failureRatio = 0.5,
            delay = 10000,
            successThreshold = 2
    )
    @Fallback(fallbackMethod = "fallback")
    public ViaCepResponse findByCep(String cep) {


        LOG.infof("Consulting CEP: %s", cep);

        return client.findByCep(cep);
    }

    public ViaCepResponse fallback(String cep) {

        LOG.warnf("ViaCEP unavailable. CEP: %s", cep);

        throw new jakarta.ws.rs.ServiceUnavailableException(
                "Address service temporarily unavailable"
        );
    }
}
