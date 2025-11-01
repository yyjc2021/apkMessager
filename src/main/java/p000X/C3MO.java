package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.3MO */
/* loaded from: classes2.dex */
public abstract class C3MO {
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean A00() {
        boolean z;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C2AO c2ao = (C2AO) C272118f.A01(66068);
        String strA3Y = ((C19F) fbSharedPreferences).A3Y(C1DM.A5O, "UNSET");
        C1BN.A09();
        if (C2AO.A04(c2ao)) {
            if (C18N.A1V(C1DO.A09, C1CO.A08(), 36315498970949455L)) {
                z = strA3Y.equals("UNSET");
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Boolean A01() {
        C470124x c470124x = (C470124x) AbstractC272018e.A06(82172);
        C24750yX.A0G(C1BN.A08(AbstractC272018e.A08(C18P.A0H(), null, 65552)), 0);
        C273418w.A0G(c470124x.A00);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean A02() throws Throwable {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        AbstractC272018e.A08(null, null, 67833);
        FbInjector.A00();
        boolean z = false;
        if (AbstractC272018e.A06(66265) != null) {
            FbInjector.A00();
            FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
            if (C120015lE.A01()) {
                C1BN.A0A();
                C28061Ce c28061Ce = C18N.A1X(C1CO.A08(), 36313570533121394L) ? C1DM.A7H : C1DM.A7G;
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA06;
                if (!fbSharedPreferences.Ac7(c28061Ce.A06(fbUserSessionImpl.A02).A06(fbUserSessionImpl.A01), false)) {
                    C1BN.A0A();
                    if (C18N.A1V(C1DO.A07, C1CO.A08(), 36313570531614055L) && !C18N.A1X(C1CO.A08(), 36313570535415173L)) {
                        z = true;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Boolean A03() throws Throwable {
        AbstractC272018e.A08(null, null, 67907);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(C18P.A0H(), null, 65552));
        C24750yX.A0G(fbUserSessionA08, 0);
        C271918d c271918dA00 = C271918d.A00(67245);
        boolean z = false;
        if (C18O.A1Y(((AnonymousClass251) C1C7.A01(null, null, fbUserSessionA08, 67908)).A00, false) && C18N.A1X(C1CO.A08(), 36321597824648930L) && ((C3LW) c271918dA00.get()).A03(fbUserSessionA08, EnumC25969CLp.A07)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
