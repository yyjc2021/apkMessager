package com.facebook.profilo.provider.libcio;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.libcio.LibcIOProvider;
import p000X.AbstractC24870yj;
import p000X.C0DX;

/* loaded from: classes.dex */
public final class LibcIOProvider extends AbstractC24870yj {
    public static final int PROVIDER_LIBC_IO = ProvidersRegistry.A00.A02("libc_io");

    public native void nativeCleanup();

    public native void nativeInitialize(MultiBufferLogger multiBufferLogger);

    public native boolean nativeIsTracingEnabled();

    public LibcIOProvider() {
        super("profilo_libcio", new Runnable() { // from class: X.013
            public static final String __redex_internal_original_name = "LibcIOProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = LibcIOProvider.PROVIDER_LIBC_IO;
                C20050pB.loadLibrary("profilo_libcio");
            }
        });
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_LIBC_IO;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(-50977711);
        nativeCleanup();
        C0DX.A09(-1560096535, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        int iA03 = C0DX.A03(1483191554);
        nativeInitialize(getLogger());
        C0DX.A09(25905291, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        if (nativeIsTracingEnabled()) {
            return PROVIDER_LIBC_IO;
        }
        return 0;
    }
}
