package io.fouad.backend;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
public class TenantsController {

	private final TenantsService tenantsService;

	public TenantsController(TenantsService tenantsService) {
		this.tenantsService = tenantsService;
	}

	@GetMapping("/tenants")
	@ResponseStatus(HttpStatus.OK)
	public PageContainer<TenantWithCurrentUserCount> getAllTenants(@RequestParam("page_index") @PositiveOrZero Integer pageIndex, // 0 based
                                  @RequestParam("results_per_page") @Min(1) @Max(20) Integer resultsPerPage) {
		return tenantsService.getAllTenants(pageIndex, resultsPerPage);
	}
}