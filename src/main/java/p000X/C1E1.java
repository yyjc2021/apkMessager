package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1E1 */
/* loaded from: classes2.dex */
public final class C1E1 {
    public final C0M4 A00 = new C271818c(66011);

    @NeverInline
    public C1E1() {
    }

    public static boolean A00() {
        return C272118f.A01(131141) == C02P.A0D;
    }

    public boolean A01() {
        Object objA01 = C272118f.A01(131141);
        if (objA01 != C02P.A0Q) {
            return objA01 == C02P.A0D;
        }
        boolean z = ((FbUserSessionImpl) ((C19p) this.A00.get()).A02()).A04;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0G(contextA00, 0);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        return z ? c16390h0A01.ABC : c16390h0A01.ABD;
    }
}
