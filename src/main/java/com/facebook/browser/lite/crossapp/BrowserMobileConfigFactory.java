package com.facebook.browser.lite.crossapp;

import android.os.Bundle;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.C47661Mm7;

/* loaded from: classes9.dex */
public final class BrowserMobileConfigFactory {
    public final Bundle sessionArguments;

    @NeverInline
    public BrowserMobileConfigFactory(Bundle bundle) {
        C24750yX.A0G(bundle, 1);
        this.sessionArguments = bundle;
    }

    public final C47661Mm7 createBrowserMobileConfig() {
        return new C47661Mm7();
    }
}
