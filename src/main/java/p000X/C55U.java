package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.55U */
/* loaded from: classes4.dex */
public final class C55U {
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C0M4 A00 = AbstractC93744aC.A0G();
    public final C0M4 A03 = C271818c.A00(16414);
    public final Set A02 = Collections.newSetFromMap(new ConcurrentHashMap());

    public static void A00(C55U c55u) {
        Iterator it = c55u.A02.iterator();
        while (it.hasNext()) {
            ((ZeroBalancePingController) ((C55T) it.next()).A08.get()).A07(AbstractC56223RyW.A00(34));
        }
    }

    public void A01(FbUserSession fbUserSession) {
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C7IU.class, null, "FetchZeroBalanceConfigsQuery", null, "fbandroid", null, -1298108437, 0, 2830716720L, 2830716720L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA0F, 453586272481763L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
        C1E6.A0C(this.A03, new C9CO(fbUserSession, this), c85303yDA03);
    }
}
