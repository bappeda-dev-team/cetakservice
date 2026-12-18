package cc.kertaskerja.cetakservice.pokin.web;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cc.kertaskerja.cetakservice.common.web.WebResponse;
import cc.kertaskerja.cetakservice.pokin.domain.PokinService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/pokin")
public class PokinController {
    private final PokinService pokinService;
    private static final Logger log = LoggerFactory.getLogger(PokinController.class);

    public PokinController(PokinService pokinService) {
        this.pokinService = pokinService;
    }

    @PostMapping("/pemda")
    @Operation(summary = "Cetak pokin pemda", description = "Cetak pokin pemda dari tematik hingga operasional mengembalikan url download pdf pokin pemda")
    public WebResponse<String> cetakPokinPemda(
            @RequestHeader("X-KK-Tenant-ID") String tenantId,
            @RequestBody @Valid CetakPokinPemdaRequest request) {
        log.info(
                "Cetak pokin Pemda: tenant={}, pokinId={}",
                tenantId,
                request.pokinId());

        String url = pokinService.cetakPokinPemda(tenantId, request.pokinId());
        return WebResponse.success(url);
    }

    @PostMapping("/opd")
    @Operation(summary = "Cetak pokin opd", description = "Cetak pokin opd by kode opd and tahun")
    public WebResponse<String> cetakPokinOpd(
            @RequestHeader("X-KK-Tenant-ID") String tenantId,
            @RequestBody @Valid CetakPokinOpdRequest request) {

        log.info(
                "Cetak pokin OPD: tenant={}, kodeOpd={}, tahun={}",
                tenantId,
                request.kodeOpd(),
                request.tahun());

        String url = pokinService.cetakPokinOpd(tenantId, request.kodeOpd(), request.tahun());
        return WebResponse.success(url);

    }
}
