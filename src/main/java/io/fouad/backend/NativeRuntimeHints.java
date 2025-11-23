package io.fouad.backend;

import org.hibernate.dialect.SQLServerDialect;
import org.springframework.aop.SpringProxy;
import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.core.DecoratingProxy;
import org.springframework.data.projection.TargetAware;

public class NativeRuntimeHints implements RuntimeHintsRegistrar {
    
    @Override
    public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
        
        hints.reflection().registerType(SQLServerDialect.class, MemberCategory.INVOKE_PUBLIC_CONSTRUCTORS);
        registerProjectionInterface(hints, User.class);
        registerProjectionInterface(hints, UserRole.class);
        registerProjectionInterface(hints, UserSimpleInfo.class);
        registerProjectionInterface(hints, Tenant.class);
        registerProjectionInterface(hints, TenantSimpleInfo.class);
    }

    private static <T> void registerProjectionInterface(RuntimeHints hints, Class<T> interfaceClass) {
        hints.proxies().registerJdkProxy(interfaceClass, TargetAware.class, SpringProxy.class, DecoratingProxy.class);
        hints.resources().registerPattern("%s.class".formatted(interfaceClass.getName().replace('.', '/')));
    }
}