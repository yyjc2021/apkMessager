package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5Tn */
/* loaded from: classes4.dex */
public final class C113375Tn {
    public static final boolean A00() {
        return (C18N.A08(C1CO.A08(), 36596402720673023L) & AbstractC113385To.A00(C0RG.A01)) != 0;
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        return (C18N.A08(C1CO.A0B(fbUserSession, 0), 36596402720673023L) & AbstractC113385To.A00(C0RG.A0C)) != 0;
    }

    public static final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return (((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36596402720673023L)) & AbstractC113385To.A00(C0RG.A0C)) != 0;
    }

    public static final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return (((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36596402720673023L)) & AbstractC113385To.A00(C0RG.A01)) != 0;
    }
}
