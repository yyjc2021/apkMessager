package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.3ky */
/* loaded from: classes3.dex */
public final class C78603ky {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(67219);

    public final boolean A00() {
        return ((FbSharedPreferences) this.A00.A00.get()).Ac7(C1DM.A6M, false) && ((AnonymousClass223) this.A01.A00.get()).A05() != EnumC78943li.A02;
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!((FbSharedPreferences) this.A00.A00.get()).Ac7(C1DM.A6N, false)) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) this.A01.A00.get()).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        return ((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726609000448L);
    }
}
