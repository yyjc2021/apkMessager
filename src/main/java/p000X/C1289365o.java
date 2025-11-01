package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.65o */
/* loaded from: classes4.dex */
public final class C1289365o {
    public long A00;
    public final C273418w A01 = C273518x.A00(65687);

    public final void A00() {
        if (this.A00 != 0) {
            AbstractC93744aC.A0O(this.A01).flowEndCancel(this.A00, CancelReason.USER_CANCELLED);
            this.A00 = 0L;
        }
    }

    public final void A01(String str) {
        C24750yX.A0G(str, 1);
        if (this.A00 == 0) {
            C0M4 c0m4 = this.A01.A00;
            this.A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(132188399);
            ((UserFlowLogger) c0m4.get()).flowStartIfNotOngoing(this.A00, new UserFlowConfig(str, false));
        }
    }
}
