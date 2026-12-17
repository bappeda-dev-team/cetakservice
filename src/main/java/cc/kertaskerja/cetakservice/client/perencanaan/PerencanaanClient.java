package cc.kertaskerja.cetakservice.client.perencanaan;

import cc.kertaskerja.cetakservice.client.perencanaan.domain.PerencanaanWebResponse;
import cc.kertaskerja.cetakservice.client.perencanaan.domain.PokinOpdCetakResponse;
import cc.kertaskerja.cetakservice.client.perencanaan.domain.PokinPemdaCetakResponse;
import cc.kertaskerja.cetakservice.tenant.TenantServiceResolver;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PerencanaanClient {
    private final RestClient restClient;
    private final TenantServiceResolver tenantServiceResolver;

    public PerencanaanClient(
            @Qualifier("perencanaanRestClient")
            RestClient restClient,
            TenantServiceResolver tenantServiceResolver
    ) {
        this.restClient = restClient;
        this.tenantServiceResolver = tenantServiceResolver;
    }

    public PokinPemdaCetakResponse getPokinPemdaCetak(String tenantId, Integer pokinId) {
        String baseUrl = tenantServiceResolver.perencanaanUrl(tenantId);

        PerencanaanWebResponse<PokinPemdaCetakResponse> response = restClient
                .get()
                .uri(baseUrl + "/pohon_kinerja/cetak/{pokinId}", pokinId)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        if (response == null || response.data() == null) {
            throw new IllegalStateException("Perencanaan service returned empty response");
        }

        return response.data();
    }

    public PokinOpdCetakResponse getPokinOpdCetak(String tenantId, String kodeOpd, Integer tahun) {
        String baseUrl = tenantServiceResolver.perencanaanUrl(tenantId);

        PerencanaanWebResponse<PokinOpdCetakResponse> response = restClient
                .get()
                .uri(baseUrl + "/pohon_kinerja_opd/cetak/{kodeOpd}/{tahun}", kodeOpd, tahun)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        if (response == null || response.data() == null) {
            throw new IllegalStateException("Perencanaan service returned empty response");
        }

        return response.data();
    }
}
