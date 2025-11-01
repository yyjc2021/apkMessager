package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5xc */
/* loaded from: classes4.dex */
public final class C126565xc {
    public final C273418w A00 = C273518x.A00(100097);

    public static final boolean A00(ThreadKey threadKey, C126565xc c126565xc) {
        if (threadKey == null) {
            return false;
        }
        if (threadKey.A15() || threadKey.A16() || threadKey.A1D() || threadKey.A06 == C2M9.A0Q) {
            return true;
        }
        return ((C41201r9) c126565xc.A00.A00.get()).A07(threadKey);
    }

    public final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        return A00(threadKey, this);
    }
}
