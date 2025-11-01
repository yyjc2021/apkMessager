package com.facebook.messenger.crashloop;

import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C0w6;
import p000X.C1Ae;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C46a;

/* loaded from: classes4.dex */
public final class CrashLoopDetectorConfigController implements C46a {
    public Context A00;
    public C1Ae A01;

    public static final void A00(CrashLoopDetectorConfigController crashLoopDetectorConfigController) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        int iAxI = (int) mobileConfigUnsafeContext.AxI(36592094864867825L);
        Context context = crashLoopDetectorConfigController.A00;
        C24750yX.A0G(context, 0);
        C0w6.A01(context, "instacrash_threshold", iAxI);
        C0w6.A01(context, "instacrash_interval", (int) mobileConfigUnsafeContext.AxI(36592094864933362L));
    }

    @Override // p000X.C46a
    public int Afn() {
        return 1551;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        C1BN.A0A();
        A00(this);
    }
}
