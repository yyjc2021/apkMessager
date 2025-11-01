package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.LEe */
/* loaded from: classes9.dex */
public final class C44957LEe {
    public long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public final void A00() {
        C0M4 c0m4 = this.A01.A00;
        this.A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(896613375);
        C18O.A1I((UserFlowLogger) c0m4.get(), "credential_manager_flow", this.A00, true);
    }

    public final void A01(String str) {
        AbstractC93744aC.A0O(this.A01).flowMarkPoint(this.A00, str);
    }

    public final void A02(String str, String str2) {
        C24750yX.A0G(str, 1);
        AbstractC93744aC.A0O(this.A01).flowEndFail(this.A00, str, str2);
        this.A00 = 0L;
    }
}
