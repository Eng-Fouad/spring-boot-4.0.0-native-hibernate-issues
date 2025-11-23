package io.fouad.backend;

import java.time.Instant;
import java.util.Optional;

public interface Tenant {
    Integer getId();
    String getCode();
    UserSimpleInfo getCreatorUser();
    Optional<UserSimpleInfo> getUpdaterUser();
    Instant getCreationTimestamp();
    Optional<Instant> getUpdateTimestamp();
}