package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1HL */
/* loaded from: classes2.dex */
public final class C1HL {
    public boolean A00;
    public final C273418w A01 = C273518x.A00(16431);
    public final InterfaceC19400o0 A02 = new C62342s4(this, 4);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.1HL) */
    public static final synchronized void A00(C1HL c1hl) {
        synchronized (c1hl) {
            if (!c1hl.A00) {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C1ZT c1zt = C1ZT.A08;
                if (c1zt == null) {
                    c1zt = new C1ZT();
                    C1ZT.A08 = c1zt;
                }
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                int iA03 = C18N.A03(mobileConfigUnsafeContext, 36605173040225829L);
                int iA032 = C18N.A03(mobileConfigUnsafeContext, 36605173040291366L);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C273418w.A0D(c1hl.A01);
                c1zt.A06 = true;
                c1zt.A00 = iA03;
                c1zt.A01 = iA032;
                c1zt.A04 = scheduledExecutorService;
                c1zt.A00();
                c1hl.A00 = true;
            }
        }
    }
}
