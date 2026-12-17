package cc.kertaskerja.cetakservice.config;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;

import jakarta.validation.constraints.NotBlank;

@ConfigurationProperties(prefix = "kertaskerja")
public record KertaskerjaProperties(
        @NotBlank String upMessage,
        List<String> allowedHosts,
        Map<String, ServiceProperties> services,
        Map<String, TenantProperties> tenants) {

    public record ServiceProperties(
            String name,
            String url,
            String version) {
    }

    public record TenantProperties(
            String perencanaanUrl,
            List<String> allowedHosts) {
    }

    public List<String> allAllowedHosts() {
        Set<String> hosts = new LinkedHashSet<>();

        if (allowedHosts != null) {
            hosts.addAll(allowedHosts);
        }

        if (tenants != null) {
            tenants.values().forEach(tenant -> {
                if (tenant.allowedHosts() != null) {
                    hosts.addAll(tenant.allowedHosts());
                }
            });
        }

        return List.copyOf(hosts);
    }
}
