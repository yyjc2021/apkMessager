package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.21u */
/* loaded from: classes2.dex */
public final class C21u {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;

    public C21u(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = C273518x.A00(65663);
        this.A06 = C273318u.A00(67220);
        this.A01 = C273518x.A00(67915);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 67918);
        this.A04 = C273518x.A00(67219);
        this.A02 = C273518x.A00(131160);
        this.A08 = C273518x.A00(16421);
        this.A05 = C273518x.A00(16437);
    }

    public static final boolean A00(C21u c21u) {
        return ((FbSharedPreferences) c21u.A03.A00.get()).AxM(AbstractC462821t.A01((C462721s) c21u.A06.A00.get(), C1DM.A6H), 0L) > 0;
    }
}
