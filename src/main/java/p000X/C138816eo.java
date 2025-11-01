package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138816eo {
    public static final C138826ep A05 = new C138826ep();
    public Bundle A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC36428HSi A03;
    public C7TL A04;

    public final boolean A00(FbUserSession fbUserSession, C34415GQg c34415GQg) {
        C7TL c7tl;
        InterfaceC36428HSi interfaceC36428HSi = this.A03;
        if (!interfaceC36428HSi.DJw()) {
            c7tl = this.A04;
            if (!c7tl.A02(this.A00, fbUserSession, c34415GQg)) {
            }
            return true;
        }
        C157207Yv c157207Yv = (C157207Yv) C273418w.A0D(this.A02);
        int iAtk = interfaceC36428HSi.Atk();
        int iAtl = interfaceC36428HSi.Atl();
        C0M4 c0m4 = c157207Yv.A00.A00;
        long jA0F = C18P.A0F(c0m4);
        C0M4 c0m42 = c157207Yv.A01.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
        C28051Cd c28051Cd = c157207Yv.A03;
        if (C065606s.A03(AbstractC065506r.A03(C06q.A05, jA0F - C18O.A06(fbSharedPreferencesA0R, c28051Cd)), AbstractC065506r.A02(C06q.A03, iAtl)) >= 0) {
            C48c c48cA0U = C18P.A0U(c0m42);
            c48cA0U.Ck8(c157207Yv.A02, 0);
            c48cA0U.commit();
            C18P.A13(c0m4, C18P.A0U(c0m42), c28051Cd);
        }
        FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m42);
        C28051Cd c28051Cd2 = c157207Yv.A02;
        if (fbSharedPreferencesA0R2.Atr(c28051Cd2, 0) < iAtk) {
            C18O.A1H(C18P.A0U(c0m42), c28051Cd2, C18N.A0R(c0m42).Atr(c28051Cd2, 0));
            c7tl = this.A04;
            if (!c7tl.A02(this.A00, fbUserSession, c34415GQg) || c7tl.A01() || c7tl.A00()) {
                return true;
            }
        }
        return false;
    }
}
