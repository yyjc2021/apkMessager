package com.facebook.profilo.provider.api;

import android.util.Log;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.api.ExternalApiProvider;
import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import p000X.AbstractC10760Rg;
import p000X.AbstractC24870yj;
import p000X.C0DX;
import p000X.C0MU;

/* loaded from: classes.dex */
public final class ExternalApiProvider extends AbstractC24870yj {
    public static final int PROVIDERS_MASK;
    public static final ExternalProvider[] PROVIDERS_TO_REGISTER;

    static {
        int i = 0;
        ExternalProvider[] externalProviderArr = {ExternalProviders.A00, ExternalProviders.A01};
        PROVIDERS_TO_REGISTER = externalProviderArr;
        int i2 = 0;
        do {
            i2 |= externalProviderArr[i].A01;
            i++;
        } while (i < 2);
        PROVIDERS_MASK = i2;
    }

    public static native void addLogger(String str, MultiBufferLogger multiBufferLogger);

    public ExternalApiProvider() {
        super("profilo_apiimpl", new Runnable() { // from class: X.00Y
            public static final String __redex_internal_original_name = "ExternalApiProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = ExternalApiProvider.PROVIDERS_MASK;
                C20050pB.loadLibrary("profilo_apiimpl");
            }
        });
        ensureSolibLoaded();
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDERS_MASK;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        return PROVIDERS_MASK & TraceEvents.sProviders;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(-454096347, C0DX.A03(-2142347049));
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(-1163784042, C0DX.A03(-1353531035));
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceStarted(TraceContext traceContext, C0MU c0mu) {
        int iA03 = C0DX.A03(-1673852710);
        ExternalProvider[] externalProviderArr = PROVIDERS_TO_REGISTER;
        int i = 0;
        do {
            ExternalProvider externalProvider = externalProviderArr[i];
            if ((traceContext.A02 & externalProvider.A01) != 0) {
                MultiBufferLogger multiBufferLogger = externalProvider.A00().A01;
                if (multiBufferLogger == null) {
                    Log.w("Profilo/ExternalApi", AbstractC10760Rg.A0k("logger for ", externalProvider.A02, " is null, is that provider initialized before ExternalApiProvider?"));
                } else {
                    addLogger(externalProvider.A02, multiBufferLogger);
                }
            }
            i++;
        } while (i < 2);
        C0DX.A09(-2114073775, iA03);
    }
}
