package com.facebook.rtc.fbwebrtc.overlayconfig.mobileconfigoverlayconfig;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC177058Qv;
import p000X.AbstractC189838wu;
import p000X.AbstractC62132rj;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0NH;
import p000X.C177018Qr;
import p000X.C177038Qt;
import p000X.C177088Qy;
import p000X.C1DO;
import p000X.C24M;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC21887Ac6;

/* loaded from: classes5.dex */
public final class MobileConfigOverlayConfigLayer extends AbstractC189838wu {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MobileConfigOverlayConfigLayer.class, "errorReporter", "getErrorReporter()Lcom/facebook/common/errorreporting/FbErrorReporter;")};
    public static final C177018Qr Companion = new C177018Qr();
    public static final String SOFTERROR_CATEGORY = "MobileConfigOverlayConfigLayer";
    public final MobileConfigUnsafeContext mobileConfig = (MobileConfigUnsafeContext) C272118f.A01(16391);
    public final C273418w errorReporter$delegate = C273518x.A00(65727);
    public final InterfaceC21887Ac6 _reporter = new C177038Qt(this);

    private final C0NH getErrorReporter() {
        return C273418w.A06(this.errorReporter$delegate);
    }

    public long fetchMC(long j) {
        C1DO c1doA01 = C1DO.A0A;
        C177088Qy c177088Qy = (C177088Qy) AbstractC177058Qv.A00.get(Long.valueOf(j));
        if (c177088Qy != null) {
            C24M c24m = new C24M(c177088Qy.A00, c177088Qy.A01);
            C1DO c1doA012 = C1DO.A01(new C1DO());
            ((AbstractC62132rj) c1doA012).A00 = true;
            C1DO c1doA013 = C1DO.A01(c1doA012);
            c1doA013.A06 = true;
            c1doA01 = C1DO.A01(c1doA013);
            c1doA01.A03 = c24m;
        }
        return this.mobileConfig.AxU(c1doA01, j);
    }

    @Override // p000X.AbstractC189838wu
    public InterfaceC21887Ac6 getReporter() {
        return this._reporter;
    }

    @Override // p000X.AbstractC189838wu
    public String getSoftErrorCategory() {
        return SOFTERROR_CATEGORY;
    }

    @Override // p000X.AbstractC189838wu
    public /* bridge */ /* synthetic */ void logMCExposure(Long l) {
        logMCExposure(l.longValue());
    }

    @Override // p000X.AbstractC189838wu
    public /* bridge */ /* synthetic */ long fetchMC(Long l) {
        return fetchMC(l.longValue());
    }

    public void logMCExposure(long j) {
        this.mobileConfig.Bfl(j);
    }
}
