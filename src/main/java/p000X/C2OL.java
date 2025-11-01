package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.2OL */
/* loaded from: classes2.dex */
public final class C2OL {
    public long A00;
    public final C273418w A01 = C273518x.A00(65687);

    public final void A00() {
        if (this.A00 != 0) {
            ((UserFlowLogger) C273418w.A0D(this.A01)).flowMarkPoint(this.A00, "login_complete");
        }
    }

    public final void A01(String str) {
        if (this.A00 != 0) {
            ((UserFlowLogger) C273418w.A0D(this.A01)).flowEndFail(this.A00, ECE.A00(466), str);
            this.A00 = 0L;
        }
    }

    public final void A02(String str) {
        C0M4 c0m4 = this.A01.A00;
        this.A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(5520147);
        C18O.A1I((UserFlowLogger) c0m4.get(), str, this.A00, true);
    }
}
