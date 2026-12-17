package cc.kertaskerja.cetakservice.tenant;

import cc.kertaskerja.cetakservice.config.KertaskerjaProperties;
import org.springframework.stereotype.Component;

@Component
public class TenantServiceResolver {
    private final KertaskerjaProperties kertaskerjaProperties;

    public TenantServiceResolver(KertaskerjaProperties kertaskerjaProperties) {
        this.kertaskerjaProperties = kertaskerjaProperties;
    }

    public KertaskerjaProperties.TenantProperties resolve(String tenantId) {
        var tenant = kertaskerjaProperties.tenants().get(tenantId);

        if (tenant == null) {
            throw new IllegalArgumentException("Tenant not found: " + tenantId);
        }

        return tenant;
    }

    public String perencanaanUrl(String tenantId) {
        return resolve(tenantId).perencanaanUrl();
    }
}
