package io.fouad.backend;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedEntityGraphs;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.projection.SpelAwareProxyProjectionFactory;

import java.util.List;

import static jakarta.persistence.CascadeType.DETACH;
import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REFRESH;

@SuppressWarnings("JpaEntityGraphsInspection")
@Table(name = "tenants")
@Entity
@NamedEntityGraphs({
	@NamedEntityGraph(name = "Tenant",
		attributeNodes = {
			@NamedAttributeNode("creatorUser"),
			@NamedAttributeNode("updaterUser")
		}
	)
})
public class TenantEntity extends AuditableEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	Integer id;
	
	@NotNull
	@Column(name = "code")
	String code;

	@OneToMany(mappedBy = "tenant", cascade = {PERSIST, MERGE, REFRESH, DETACH}, fetch = FetchType.LAZY) // inverse side
	List<UserEntity> users;
	
	public Tenant toTenant() {
		return new SpelAwareProxyProjectionFactory().createProjection(Tenant.class, this);
	}
	
	public TenantSimpleInfo toTenantSimpleInfo() {
		return new SpelAwareProxyProjectionFactory().createProjection(TenantSimpleInfo.class, this);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof TenantEntity)) return false;
		return id != null && id.equals(((TenantEntity) o).getId());
	}
	
	@Override
	public int hashCode() {
		return getClass().hashCode();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public List<UserEntity> getUsers() {
		return users;
	}

	public void setUsers(List<UserEntity> users) {
		this.users = users;
	}
}