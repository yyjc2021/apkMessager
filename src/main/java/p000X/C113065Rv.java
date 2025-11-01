package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.5Rv */
/* loaded from: classes4.dex */
public final class C113065Rv {
    public long A00;
    public String A01;
    public boolean A02;
    public final C273418w A03 = C273518x.A00(65687);

    public final void A00() {
        this.A02 = false;
        if (this.A00 != 0) {
            new C22410AlA(CancelReason.SYSTEM_CANCELLED, this, 24).invoke();
        }
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C186688qS c186688qS = new C186688qS(14, fbUserSession, this);
        if (this.A00 != 0) {
            c186688qS.invoke();
        }
    }

    public final void A02(String str) {
        if (this.A00 != 0) {
            if (this.A01 == null) {
                return;
            } else {
                new C22410AlA(CancelReason.SYSTEM_CANCELLED, this, 24).invoke();
            }
        }
        if (this.A02) {
            return;
        }
        C0M4 c0m4 = this.A03.A00;
        this.A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(1049886721);
        this.A01 = null;
        ((UserFlowLogger) c0m4.get()).flowStart(this.A00, new UserFlowConfig(str, false));
        this.A02 = true;
    }
}
