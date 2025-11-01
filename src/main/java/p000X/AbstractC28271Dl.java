package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Dl */
/* loaded from: classes2.dex */
public abstract class AbstractC28271Dl {
    public static final C18t A00 = new C18t(C0RG.A01, new C62512sL(2));

    public static C1B0 A00() {
        Context contextA00 = FbInjector.A00();
        C271818c c271818cA00 = C271818c.A00(65919);
        C271818c c271818cA002 = C271818c.A00(16950);
        C1D4 c1d4 = (C1D4) AbstractC272018e.A05(131097);
        C271818c c271818cA003 = C271818c.A00(131763);
        Set setA02 = C272118f.A02(96);
        C49Q c49q = (C49Q) C272118f.A01(131087);
        C62502sK c62502sK = new C62502sK(1);
        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
        C1F8 c1f8 = (C1F8) C271918d.A00(65774).get();
        C24750yX.A0H(c1f8, 1, fbUserSessionA02);
        C3SU c3su = new C3SU();
        c3su.A01 = c1f8;
        c3su.A00 = fbUserSessionA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC27641Ak.A00(contextA00, c271818cA00, c271818cA002, c271818cA003, C271818c.A00(131248), C271818c.A00(131772), C271818c.A00(114759), c62502sK, c49q, c3su, c1d4, setA02, 4);
    }
}
