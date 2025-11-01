package com.facebook.distribgw.client;

import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes2.dex */
public class DGWFallbackConfig {
    public final String fallbackDomain;
    public String fallbackReasons;
    public final boolean isFallbackEnabled;
    public int numFailuresForFallback;

    public DGWFallbackConfig(boolean z, String str, int i, String str2) {
        this.isFallbackEnabled = z;
        this.fallbackDomain = str;
        this.numFailuresForFallback = i;
        this.fallbackReasons = str2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{isFallbackEnabled:");
        sbA0k.append(this.isFallbackEnabled);
        sbA0k.append(",fallbackDomain:");
        sbA0k.append(this.fallbackDomain);
        sbA0k.append(",numFailuresForFallback:");
        sbA0k.append(this.numFailuresForFallback);
        sbA0k.append(",fallbackReasons:");
        sbA0k.append(this.fallbackReasons);
        return C18O.A0n(sbA0k);
    }
}
