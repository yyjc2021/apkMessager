package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1YA */
/* loaded from: classes2.dex */
public final class C1YA {
    public final boolean A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return A01(C1BN.A06(interfaceC90234Iy));
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (EndToEnd.isRunningEndToEndTest() && C0Nt.A02() && C18N.A1X(C1CO.A03(), 72339618771110158L)) {
            return true;
        }
        String str = C1CL.A02(fbUserSession).mUserId;
        if (str == null || str.length() <= 0) {
            return false;
        }
        C28051Cd c28051CdA0S = C18N.A0S(C1YB.A08, str);
        C24750yX.A0C(c28051CdA0S);
        return ((FbSharedPreferences) C272118f.A01(65663)).Ac7(c28051CdA0S, false);
    }
}
