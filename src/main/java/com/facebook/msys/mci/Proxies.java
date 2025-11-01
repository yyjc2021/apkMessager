package com.facebook.msys.mci;

import p000X.AbstractC52351Ple;
import p000X.C1HP;
import p000X.C1US;

/* loaded from: classes2.dex */
public class Proxies {
    public static boolean sConfigured;

    static {
        C1US.A00();
    }

    public static synchronized void configure(ProxyProvider proxyProvider) {
        if (sConfigured) {
            throw new IllegalStateException();
        }
        sConfigured = true;
        if (C1HP.A00(20)) {
            AbstractC52351Ple.A00 = proxyProvider.getMediaTranscoder();
        }
        configureInternal(proxyProvider);
    }

    public static native void configureInternal(ProxyProvider proxyProvider);

    public static boolean isMCPEnabledForProxies(int i) {
        return C1HP.A00(i);
    }
}
