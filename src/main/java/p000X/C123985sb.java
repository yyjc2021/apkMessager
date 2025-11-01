package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5sb */
/* loaded from: classes4.dex */
public final class C123985sb {
    public final C273418w A01 = C273318u.A00(66453);
    public final C273418w A00 = C273318u.A00(68171);

    @NeverInline
    public static final boolean A00(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0A(fbUserSession), 36313901247897531L);
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0A(fbUserSession), 36313901245145003L);
    }

    public final Integer A02(FbUserSession fbUserSession) {
        if (!A03(fbUserSession)) {
            return null;
        }
        int iA0A = (int) C18N.A0A(C1DO.A0A, C1CO.A08(), 36595376222374663L);
        if (iA0A != 0) {
            return Integer.valueOf(iA0A);
        }
        return null;
    }

    public final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A01.A00.get();
        if (!C123995sc.A00()) {
            return false;
        }
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36313901243309987L);
    }
}
