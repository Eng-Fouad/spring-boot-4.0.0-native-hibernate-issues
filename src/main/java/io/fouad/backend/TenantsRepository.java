package io.fouad.backend;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TenantsRepository extends JpaRepository<UserEntity, Integer> {

    @Query("""
		SELECT NEW io.fouad.backend.TenantWithCurrentUserCount(
			   t.id, t.code, COUNT(u0), u1.id, u1.username,
			   u2.id, u2.username, t.creationTimestamp, t.updateTimestamp)
		FROM TenantEntity t
		LEFT JOIN UserEntity u0 ON u0.tenant = t AND u0.deleted = FALSE
		LEFT JOIN UserEntity u1 ON u1 = t.creatorUser
		LEFT JOIN UserEntity u2 ON u2 = t.updaterUser
		WHERE t.deleted = FALSE
		GROUP BY t.id, t.code, u1.id, u1.username,
			     u2.id, u2.username, t.creationTimestamp, t.updateTimestamp
		""")
    Page<TenantWithCurrentUserCount> queryAllByDeletedIsFalse(Pageable pageable);
}