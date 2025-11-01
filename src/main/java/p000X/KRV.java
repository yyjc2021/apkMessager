package p000X;

import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;

/* loaded from: classes8.dex */
public final class KRV implements Runnable {
    public static final String __redex_internal_original_name = "FiniteLiveLocationSendingEngine$1";
    public final /* synthetic */ C41699Jm1 A00;

    public KRV(C41699Jm1 c41699Jm1) {
        this.A00 = c41699Jm1;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41699Jm1 c41699Jm1 = this.A00;
        if (c41699Jm1.A06.equals(C0RG.A0N)) {
            JW7 jw7 = c41699Jm1.A05;
            LiveLocationForegroundService liveLocationForegroundService = jw7.A01;
            C117245fE c117245fE = (C117245fE) ECG.A0t(liveLocationForegroundService.A00);
            if (c117245fE.A00 != null) {
                ((InterfaceC44514Kxw) c117245fE.A04.get()).DDH(c117245fE.A00);
                c117245fE.A00 = null;
            }
            AbstractC36438HSt.A1S(liveLocationForegroundService);
            AbstractC272018e.A05(82532);
            C117245fE c117245fE2 = (C117245fE) ECG.A0t(jw7.A01.A00);
            AbstractC272018e.A09(c117245fE2.A01, 82532);
            C117245fE.A00(c117245fE2, C0RG.A01);
            c41699Jm1.A06 = C0RG.A0Y;
        }
    }
}
