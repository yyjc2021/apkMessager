package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5Tf */
/* loaded from: classes4.dex */
public final class C113295Tf {
    public final C273418w A00 = C273518x.A00(100097);
    public final C273418w A01 = C273318u.A00(67523);

    public final Integer A00(ThreadKey threadKey) {
        boolean zAc4;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!threadKey.A15()) {
            if (!((C41201r9) this.A00.A00.get()).A07(threadKey)) {
                return C0RG.A00;
            }
            if (threadKey.A06 != C2M9.A0S && !threadKey.A1J()) {
                zAc4 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36319897019498275L);
            }
            return C0RG.A0C;
        }
        C273418w.A0G(this.A01);
        zAc4 = C30341Nf.A09();
        if (zAc4) {
            return C0RG.A01;
        }
        return C0RG.A0C;
    }
}
