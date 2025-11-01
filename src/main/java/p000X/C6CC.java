package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6CC */
/* loaded from: classes4.dex */
public final class C6CC {
    public final C273418w A01 = C273518x.A00(67656);
    public final C273418w A00 = C273518x.A00(67762);

    public static final boolean A00(C6CC c6cc) {
        return ((C1YA) c6cc.A01.A00.get()).A00() || !((C34781ei) c6cc.A00.A00.get()).A0p();
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return !A00(this) && C18N.A1X(C1CO.A08(), 36323766783201905L) && C18N.A1X(C1CO.A08(), 36323766784643706L);
    }

    public final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (A00(this)) {
            return false;
        }
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323766784250488L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341736189664853L);
    }

    public final boolean A03(FbUserSession fbUserSession, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 0);
        if (A00(this) || capabilities == null || !capabilities.A00(258) || A00(this)) {
            return false;
        }
        return C18N.A1X(C1CO.A08(), 36323766783201905L);
    }
}
