package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GQJ {
    public boolean A00;
    public boolean A01;
    public final long A02;
    public final EnumC134146Rn A03;
    public final ThreadKey A04;
    public final UserFlowConfig A05;
    public final UserFlowLogger A06;
    public final FbUserSession A07;
    public final /* synthetic */ C34361GJw A08;

    public GQJ(FbUserSession fbUserSession, EnumC134146Rn enumC134146Rn, ThreadKey threadKey, C34361GJw c34361GJw, UserFlowConfig userFlowConfig, UserFlowLogger userFlowLogger, long j) {
        C24750yX.A0G(userFlowLogger, 7);
        this.A08 = c34361GJw;
        this.A07 = fbUserSession;
        this.A04 = threadKey;
        this.A02 = j;
        this.A05 = userFlowConfig;
        this.A03 = enumC134146Rn;
        this.A06 = userFlowLogger;
    }

    public static final void A00(FbUserSession fbUserSession, GQJ gqj) {
        C24750yX.A0G(fbUserSession, 0);
        if (A01(gqj)) {
            if (gqj.A00) {
                gqj.A02();
            } else {
                if (gqj.A01) {
                    return;
                }
                gqj.A06.flowEndCancel(gqj.A02, CancelReason.USER_CANCELLED);
                C34361GJw.A00(gqj.A04, gqj.A08);
            }
        }
    }

    public static final boolean A01(GQJ gqj) {
        boolean zEquals;
        C34361GJw c34361GJw = gqj.A08;
        ThreadKey threadKey = gqj.A04;
        Map map = c34361GJw.A01;
        synchronized (map) {
            zEquals = gqj.equals(map.get(threadKey));
        }
        if (zEquals) {
            return true;
        }
        C34361GJw.A00(threadKey, c34361GJw);
        return false;
    }

    public final void A02() {
        if (A01(this)) {
            this.A00 = false;
            UserFlowLogger userFlowLogger = this.A06;
            long j = this.A02;
            userFlowLogger.flowMarkPoint(j, "csam_metadata_group_block_leave_group_confirmation_end");
            userFlowLogger.flowEndSuccess(j);
            C34361GJw.A00(this.A04, this.A08);
        }
    }
}
