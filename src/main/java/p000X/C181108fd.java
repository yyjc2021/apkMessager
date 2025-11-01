package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.8fd */
/* loaded from: classes5.dex */
public final class C181108fd {
    public long A00;
    public String A01;
    public final C273418w A02 = C273518x.A00(65687);

    public final void A00(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A00 != 0) {
            A04(C18M.A00(246), null);
        }
        this.A01 = str2;
        C0M4 c0m4 = this.A02.A00;
        this.A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(431694022);
        ((UserFlowLogger) c0m4.get()).flowStartIfNotOngoing(this.A00, new UserFlowConfig(str, true));
    }

    public final void A01(String str) {
        if (this.A00 != 0) {
            if (str == null || str.equals(this.A01)) {
                AbstractC93744aC.A0O(this.A02).flowEndSuccess(this.A00);
                this.A00 = 0L;
            }
        }
    }

    public final void A02(String str, String str2) {
        C24750yX.A0G(str2, 2);
        if (this.A00 != 0) {
            AbstractC93744aC.A0O(this.A02).flowAnnotate(this.A00, str, str2);
        }
    }

    public final void A03(String str, String str2) {
        if (this.A00 != 0) {
            if (str2 == null || str2.equals(this.A01)) {
                AbstractC93744aC.A0O(this.A02).flowMarkPoint(this.A00, str);
            }
        }
    }

    public final void A04(String str, String str2) {
        if (this.A00 != 0) {
            if (str2 == null || str2.equals(this.A01)) {
                AbstractC93744aC.A0O(this.A02).flowEndCancel(this.A00, str);
                this.A00 = 0L;
            }
        }
    }

    public final void A05(String str, String str2) {
        if (this.A00 != 0) {
            AbstractC93744aC.A0O(this.A02).flowEndFail(this.A00, str, str2);
            this.A00 = 0L;
        }
    }
}
