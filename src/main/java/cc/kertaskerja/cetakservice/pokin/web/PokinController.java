package cc.kertaskerja.cetakservice.pokin.web;

import cc.kertaskerja.cetakservice.pokin.domain.PokinService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import cc.kertaskerja.cetakservice.common.web.WebResponse;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/pokin")
public class PokinController {
    private final PokinService pokinService;

    public PokinController(PokinService pokinService) {
        this.pokinService = pokinService;
    }

    @PostMapping("/pemda")
    @Operation(summary = "Cetak pokin pemda",
            description = "Cetak pokin pemda dari tematik hingga operasional mengembalikan url download pdf pokin pemda")
    public WebResponse<String> cetakPokinPemda(
            @RequestHeader("X-KK-Tenant-ID") String tenantId,
            @RequestBody
            @Valid
            CetakPokinPemdaRequest request
    ) {
        String url = pokinService.cetakPokinPemda(tenantId, request.pokinId());
        return WebResponse.success(url);
    }

    @PostMapping("/opd")
    @Operation(summary = "Cetak pokin opd", description = "Cetak pokin opd by kode opd and tahun")
    public WebResponse<String> cetakPokinOpd(
            @RequestHeader("X-KK-Tenant-ID") String tenantId,
            @RequestBody
            @Valid
            CetakPokinOpdRequest request) {

        String url = pokinService.cetakPokinOpd(tenantId, request.kodeOpd(), request.tahun());
        return WebResponse.success(url);

    }

}
