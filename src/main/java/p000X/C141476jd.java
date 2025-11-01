package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6jd */
/* loaded from: classes4.dex */
public final class C141476jd {
    public final C273418w A00 = C273318u.A00(68345);
    public final C273418w A01 = C273518x.A00(65663);

    public static final boolean A00(FbUserSession fbUserSession, C141476jd c141476jd) {
        return ((FbSharedPreferences) c141476jd.A01.A00.get()).Ac7(C28061Ce.A01.A03(C1DM.A5H, ((FbUserSessionImpl) fbUserSession).A02), false);
    }
}
