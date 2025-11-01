package com.facebook.mobileconfig.init.appinit.p076fb;

import com.facebook.common.dextricks.Constants;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import dalvik.annotation.optimization.NeverInline;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class FbMobileConfigSessionlessAppInitRegistrar {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FbMobileConfigSessionlessAppInitRegistrar.class, "appInitCallbacks", "getAppInitCallbacks()Lcom/facebook/mobileconfig/init/appinit/interfaces/MobileConfigSessionlessAppInitCallbacks;")};
    public final C273418w appInitCallbacks$delegate = C273518x.A00(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);

    @NeverInline
    private final MobileConfigSessionlessInit getAppInitCallbacks() {
        return (MobileConfigSessionlessInit) C273418w.A0D(this.appInitCallbacks$delegate);
    }

    public final void onE2ESessionlessMobileConfigForcedFetch() {
        getAppInitCallbacks().onE2ESessionlessMobileConfigForcedFetch();
    }

    public final void onSessionlessMobileConfigInit() {
        getAppInitCallbacks().onSessionlessMobileConfigInit();
    }

    public final void onSessionlessMobileConfigLaterInit() {
        getAppInitCallbacks().onSessionlessMobileConfigLaterInit();
    }
}
