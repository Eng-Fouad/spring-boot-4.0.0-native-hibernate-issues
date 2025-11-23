package io.fouad.backend;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TenantsServiceImpl implements TenantsService {

	private final TenantsRepository tenantsRepository;

	@Lazy
	public TenantsServiceImpl(TenantsRepository tenantsRepository) {
		this.tenantsRepository = tenantsRepository;
	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, readOnly = true)
	public PageContainer<TenantWithCurrentUserCount> getAllTenants(int pageIndex, int resultsPerPage) {
        Page<TenantWithCurrentUserCount> tenantsPage = tenantsRepository.queryAllByDeletedIsFalse(PageRequest.of(pageIndex, resultsPerPage));
        return PageContainer.ofPage(tenantsPage);
    }
}