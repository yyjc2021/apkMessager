package p000X;

import com.facebook.quicklog.reliability.CancelReason;

/* loaded from: classes8.dex */
public final class JWM {
    public long A00;
    public final C273418w A01 = C273518x.A00(65687);

    public final void A00(String str) {
        if (this.A00 != 0) {
            C0M4 c0m4 = this.A01.A00;
            AbstractC22355AkG.A0b(c0m4).flowMarkPoint(this.A00, "cancelled_new_flow_started");
            AbstractC22355AkG.A0b(c0m4).flowEndCancel(this.A00, CancelReason.SYSTEM_CANCELLED);
        }
        C0M4 c0m42 = this.A01.A00;
        this.A00 = AbstractC22355AkG.A0b(c0m42).generateNewFlowId(238956515);
        C18O.A1I(AbstractC22355AkG.A0b(c0m42), "flex_autoflex_transition", this.A00, true);
        AbstractC22355AkG.A0b(c0m42).flowAnnotate(this.A00, "carrier_id", str);
    }
}
