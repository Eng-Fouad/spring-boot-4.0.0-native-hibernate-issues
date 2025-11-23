package io.fouad.backend;

public interface TenantsService {
    PageContainer<TenantWithCurrentUserCount> getAllTenants(int pageIndex, int resultsPerPage);
}