package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.45t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C875645t {
    public final C273418w A02 = C273518x.A00(65687);
    public final long A00 = A00(this).generateFlowId(70323856, 0);
    public final boolean A01 = C18N.A1X((InterfaceC90164Io) C273418w.A0D(C273518x.A00(131091)), 36323350171111595L);

    public static final UserFlowLogger A00(C875645t c875645t) {
        return (UserFlowLogger) c875645t.A02.A00.get();
    }

    public static final void A01(C875645t c875645t, String str, String str2) {
        UserFlowLogger userFlowLoggerA00 = A00(c875645t);
        long j = c875645t.A00;
        if (!userFlowLoggerA00.isOngoingFlow(j) || str == null || str2 == null) {
            return;
        }
        A00(c875645t).flowAnnotate(j, str, str2);
    }

    public final void A02(C23962BSz c23962BSz, String str) {
        C24750yX.A0G(c23962BSz, 0);
        C24750yX.A0G(str, 1);
        A01(this, c23962BSz.A00, str);
    }

    public final void A03(BT1 bt1) {
        C24750yX.A0G(bt1, 0);
        UserFlowLogger userFlowLoggerA00 = A00(this);
        long j = this.A00;
        if (userFlowLoggerA00.isOngoingFlow(j)) {
            A00(this).flowMarkPoint(j, bt1.A01);
            A00(this).flowAnnotateWithCrucialData(j, "lc", bt1.A00);
            A00(this).flowEndSuccess(j);
        }
    }

    public final void A04(BT1 bt1) {
        C24750yX.A0G(bt1, 1);
        UserFlowLogger userFlowLoggerA00 = A00(this);
        long j = this.A00;
        if (userFlowLoggerA00.isOngoingFlow(j)) {
            A00(this).flowMarkPoint(j, bt1.A01);
            A00(this).flowAnnotateWithCrucialData(j, "lc", bt1.A00);
        }
    }
}
