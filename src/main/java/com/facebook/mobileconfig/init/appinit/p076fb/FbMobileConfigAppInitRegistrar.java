package com.facebook.mobileconfig.init.appinit.p076fb;

import com.facebook.mobileconfig.init.MobileConfigInit;
import dalvik.annotation.optimization.NeverInline;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C19p;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class FbMobileConfigAppInitRegistrar {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FbMobileConfigAppInitRegistrar.class, "appInitCallbacks", "getAppInitCallbacks()Lcom/facebook/mobileconfig/init/appinit/interfaces/MobileConfigAppInitCallbacks;")};
    public final C273418w appInitCallbacks$delegate = C273518x.A00(16489);

    @NeverInline
    private final MobileConfigInit getAppInitCallbacks() {
        return (MobileConfigInit) C273418w.A0D(this.appInitCallbacks$delegate);
    }

    public final void onE2ESessionedMobileConfigForcedFetch() {
        getAppInitCallbacks().onE2ESessionedMobileConfigForcedFetch();
    }

    public final void onSessionedMobileConfigInit() {
        getAppInitCallbacks().onSessionedMobileConfigInit();
    }

    public final void onSessionedMobileConfigLaterInit() {
        getAppInitCallbacks().onSessionedMobileConfigLaterInit(((C19p) C272118f.A01(66011)).A02());
    }
}
