package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1dv */
/* loaded from: classes2.dex */
public final class C34421dv {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(66011);

    public static final boolean A00(FbUserSession fbUserSession) {
        return C18N.A1V(C1DO.A07, C1CO.A0A(fbUserSession), 36325493360253485L);
    }

    public final boolean A01() {
        C0M4 c0m4 = this.A01.A00;
        ((C19p) c0m4.get()).A02();
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36606968336818201L);
        if (jAxI == 1) {
            return true;
        }
        if (jAxI != 2) {
            String str = ((FbUserSessionImpl) ((C19p) c0m4.get()).A02()).A02;
            if (str.length() > 0) {
                C28051Cd c28051Cd = (C28051Cd) C1YB.A09.A06(str);
                C24750yX.A0C(c28051Cd);
                return ((FbSharedPreferences) this.A00.A00.get()).Ac7(c28051Cd, false);
            }
        }
        return false;
    }

    public final boolean A02() {
        ((C19p) C273418w.A0D(this.A01)).A02();
        return C18N.A1X(C1CO.A08(), 2342168502573619754L);
    }
}
