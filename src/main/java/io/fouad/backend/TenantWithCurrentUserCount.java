package io.fouad.backend;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;

public class TenantWithCurrentUserCount {

    Integer id;
    String code;
    Integer currentUserCount;
    UserSimpleInfo creatorUser;
    Optional<UserSimpleInfo> updaterUser;
    Instant creationTimestamp;
    Optional<Instant> updateTimestamp;
    
    public TenantWithCurrentUserCount(Integer id, String code, Long currentUserCount,
                                      Integer creatorUserId, String creatorUserUsername,
                                      Integer updaterUserId, String updaterUserUsername,
                                      Instant creationTimestamp, Instant updateTimestamp) {
        this.id = id;
        this.code = code;
        this.currentUserCount = currentUserCount != null ? currentUserCount.intValue() : null;
        this.creatorUser = new UserSimpleInfo() {
            @Override
            public Integer getId() {
                return creatorUserId;
            }
            
            @Override
            public String getUsername() {
                return creatorUserUsername;
            }
        };
        
        if (updaterUserId != null) this.updaterUser = Optional.of(new UserSimpleInfo() {
            @Override
            public Integer getId() {
                return updaterUserId;
            }
            
            @Override
            public String getUsername() {
                return updaterUserUsername;
            }
        });
        else this.updaterUser = Optional.empty();
        this.creationTimestamp = creationTimestamp;
        this.updateTimestamp = Optional.ofNullable(updateTimestamp);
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

    public Integer getCurrentUserCount() {
        return currentUserCount;
    }

    public void setCurrentUserCount(Integer currentUserCount) {
        this.currentUserCount = currentUserCount;
    }

    public UserSimpleInfo getCreatorUser() {
        return creatorUser;
    }

    public void setCreatorUser(UserSimpleInfo creatorUser) {
        this.creatorUser = creatorUser;
    }

    public Optional<UserSimpleInfo> getUpdaterUser() {
        return updaterUser;
    }

    public void setUpdaterUser(Optional<UserSimpleInfo> updaterUser) {
        this.updaterUser = updaterUser;
    }

    public Instant getCreationTimestamp() {
        return creationTimestamp;
    }

    public void setCreationTimestamp(Instant creationTimestamp) {
        this.creationTimestamp = creationTimestamp;
    }

    public Optional<Instant> getUpdateTimestamp() {
        return updateTimestamp;
    }

    public void setUpdateTimestamp(Optional<Instant> updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TenantWithCurrentUserCount that = (TenantWithCurrentUserCount) o;
        return Objects.equals(id, that.id) && Objects.equals(code, that.code) &&
                Objects.equals(currentUserCount, that.currentUserCount) &&
                Objects.equals(creatorUser, that.creatorUser) &&
                Objects.equals(updaterUser, that.updaterUser) &&
                Objects.equals(creationTimestamp, that.creationTimestamp) &&
                Objects.equals(updateTimestamp, that.updateTimestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, code, currentUserCount, creatorUser, updaterUser, creationTimestamp, updateTimestamp);
    }

    @Override
    public String toString() {
        return "TenantWithCurrentUserCount{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", currentUserCount=" + currentUserCount +
                ", creatorUser=" + creatorUser +
                ", updaterUser=" + updaterUser +
                ", creationTimestamp=" + creationTimestamp +
                ", updateTimestamp=" + updateTimestamp +
                '}';
    }
}