package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC119995lC {
    public static final boolean A00(FbUserSession fbUserSession) {
        C271918d c271918d = new C271918d(67833);
        if (!C1CL.A02(fbUserSession).mIsPageContext) {
            return false;
        }
        c271918d.get();
        InterfaceC76703fo interfaceC76703foA00 = ((C3Ck) C1C7.A05(fbUserSession, 131597)).A00();
        C24750yX.A0C(interfaceC76703foA00);
        if (interfaceC76703foA00.Ac4(54324734929666186L) || interfaceC76703foA00.Ac4(54324734929993868L)) {
            return !((FbSharedPreferences) C272118f.A01(65663)).Ac7(C1DM.A7F, false);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(FbUserSession fbUserSession) {
        C28061Ce c28061Ce;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        AbstractC272018e.A05(67833);
        if (C120015lE.A01()) {
            C1BN.A0A();
            c28061Ce = C18N.A1X(C1CO.A08(), 36313570533121394L) ? C1DM.A7H : C1DM.A7G;
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        boolean zAc7 = fbSharedPreferences.Ac7(c28061Ce.A06(fbUserSessionImpl.A02).A06(fbUserSessionImpl.A01), false);
        if (!C1CL.A02(fbUserSession).mIsPageContext || zAc7) {
            return false;
        }
        C1BN.A0A();
        return C18N.A1V(C1DO.A07, C1CO.A08(), 36313570531614055L) && C18N.A1X(C1CO.A08(), 36313570535415173L);
    }
}
