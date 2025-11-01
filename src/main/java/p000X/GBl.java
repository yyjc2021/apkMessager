package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GBl {
    public final FOI A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        FOI foiA00 = A01(fbUserSession, threadKey).A00();
        return foiA00 == null ? FOI.EMPTY_THREAD : foiA00;
    }

    public final EnumC32502FMu A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        if (threadKey == null) {
            return EnumC32502FMu.A07;
        }
        if (threadKey.A12()) {
            return EnumC32502FMu.A0E;
        }
        if (threadKey.A11()) {
            return EnumC32502FMu.A0F;
        }
        if (!threadKey.A1L()) {
            if (ThreadKey.A0k(threadKey)) {
                return EnumC32502FMu.A06;
            }
            if (threadKey.A1Q()) {
                return EnumC32502FMu.A0G;
            }
            if (ThreadKey.A0q(threadKey)) {
                User userA02 = ((C1072752b) C1C7.A05(fbUserSession, 49244)).A02(threadKey);
                return (userA02 == null || !userA02.A0D()) ? EnumC32502FMu.A03 : EnumC32502FMu.A0C;
            }
            if (threadKey.A17()) {
                return EnumC32502FMu.A04;
            }
            if (!threadKey.A18()) {
                return EnumC32502FMu.A0I;
            }
        }
        return EnumC32502FMu.A08;
    }
}
