package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* loaded from: classes7.dex */
public final class GDP {
    public final UserFlowLogger A01 = (UserFlowLogger) C272118f.A01(65687);
    public long A00 = 0;

    public void A00() {
        if (C18P.A1Q(98344)) {
            long j = this.A00;
            if (j != 0) {
                this.A01.flowEndCancel(j, CancelReason.USER_CANCELLED);
                this.A00 = 0L;
            }
        }
    }

    public void A01() {
        if (C18P.A1Q(98344)) {
            long j = this.A00;
            if (j != 0) {
                this.A01.flowEndSuccess(j);
                this.A00 = 0L;
            }
        }
    }

    public void A02(String str) {
        if (C18P.A1Q(98344)) {
            long j = this.A00;
            if (j != 0) {
                this.A01.flowEndFail(j, str, null);
                this.A00 = 0L;
            }
        }
    }
}
