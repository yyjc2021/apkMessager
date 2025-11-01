package com.facebook.profilo.provider.mappings;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.mappings.MemoryMappingsProvider;
import p000X.AbstractC24870yj;
import p000X.C0DX;

/* loaded from: classes.dex */
public final class MemoryMappingsProvider extends AbstractC24870yj {
    public static final int PROVIDER_MAPPINGS = ProvidersRegistry.A00.A02("memory_mappings");

    public static native void nativeLogMappings(MultiBufferLogger multiBufferLogger);

    public MemoryMappingsProvider() {
        super("profilo_mappings", new Runnable() { // from class: X.01B
            public static final String __redex_internal_original_name = "MemoryMappingsProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = MemoryMappingsProvider.PROVIDER_MAPPINGS;
                C20050pB.loadLibrary("profilo_mappings");
            }
        });
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_MAPPINGS;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        return PROVIDER_MAPPINGS;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(-885041157);
        nativeLogMappings(getLogger());
        C0DX.A09(2064528385, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(-704850538, C0DX.A03(-1170798414));
    }
}
