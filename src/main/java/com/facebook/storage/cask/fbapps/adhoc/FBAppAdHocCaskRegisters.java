package com.facebook.storage.cask.fbapps.adhoc;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC89554Fs;
import p000X.C0M4;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2OQ;
import p000X.C2OR;
import p000X.C50692Lg;
import p000X.InterfaceC88924Cq;

/* loaded from: classes4.dex */
public final class FBAppAdHocCaskRegisters {
    public final C273418w A01 = C273518x.A00(131131);
    public final C0M4 A00 = C273518x.A00(131091);

    @NeverInline
    public FBAppAdHocCaskRegisters() {
    }

    public final void registerAdhocPaths() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get());
        long jAxI = mobileConfigUnsafeContext.AxI(36594461393357020L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36594461393291483L);
        C2OQ c2oq = new C2OQ();
        C50692Lg c50692Lg = new C50692Lg();
        c50692Lg.A00 = jAxI << 20;
        c50692Lg.A01 = jAxI2 << 20;
        c50692Lg.A04 = true;
        c2oq.A01(c50692Lg.A01());
        ((AbstractC89554Fs) this.A01.A00.get()).AZT(new C2OR(c2oq), 755610421);
    }
}
