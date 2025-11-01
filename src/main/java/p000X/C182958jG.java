package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.8jG */
/* loaded from: classes5.dex */
public final class C182958jG {
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public final C273418w A00 = C273518x.A00(65663);

    static {
        C28061Ce c28061CeA02 = C28081Cg.A02(AbstractC28041Cc.A0B, "co_presence");
        A05 = c28061CeA02;
        A04 = c28061CeA02.A06("co_presence_status_allowed_by_user");
        A02 = c28061CeA02.A06("nux_acknowledged_by_user_int");
        A03 = c28061CeA02.A06("times_tooltip_seen_by_user_int");
        A01 = c28061CeA02.A06("times_header_qp_seen_by_user");
    }

    public final int A00(FbUserSession fbUserSession, C28061Ce c28061Ce) {
        return C273418w.A0B(this.A00).Atr(C28061Ce.A01.A03(c28061Ce, ((FbUserSessionImpl) fbUserSession).A00), 0);
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C28061Ce c28061Ce = A04;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04) {
            return true;
        }
        return ((FbSharedPreferences) this.A00.A00.get()).Ac7(C28061Ce.A01.A03(c28061Ce, fbUserSessionImpl.A00), true);
    }
}
