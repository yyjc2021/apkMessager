package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* loaded from: classes8.dex */
public abstract class JFY {
    public static final boolean A00(PlayerOrigin playerOrigin, C6J9 c6j9, boolean z) {
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (playerOrigin != null && C24750yX.areEqual(EnumC131616Hn.A03.toString(), playerOrigin.A00)) {
            C24750yX.A0G(fbUserSessionA02, 0);
            if (z && C18N.A1X(C1CO.A08(), 36315928467614153L)) {
                return true;
            }
        }
        return HVB.A04(c6j9);
    }
}
