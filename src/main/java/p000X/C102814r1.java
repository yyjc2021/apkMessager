package p000X;

import android.net.ConnectivityManager;
import java.util.List;

/* renamed from: X.4r1 */
/* loaded from: classes4.dex */
public final class C102814r1 {
    public final List A00;

    public C102814r1(C102614qg c102614qg) {
        C24750yX.A0G(c102614qg, 1);
        AbstractC44830L7m abstractC44830L7m = c102614qg.A02;
        C24750yX.A0G(abstractC44830L7m, 1);
        C102824r2 c102824r2 = new C102824r2(abstractC44830L7m);
        C102644qj c102644qj = c102614qg.A01;
        C24750yX.A0G(c102644qj, 1);
        C102834r3 c102834r3 = new C102834r3(c102644qj);
        AbstractC44830L7m abstractC44830L7m2 = c102614qg.A04;
        C24750yX.A0G(abstractC44830L7m2, 1);
        C102844r4 c102844r4 = new C102844r4(abstractC44830L7m2);
        AbstractC44830L7m abstractC44830L7m3 = c102614qg.A03;
        C24750yX.A0G(abstractC44830L7m3, 1);
        C102854r5 c102854r5 = new C102854r5(abstractC44830L7m3);
        C4r6 c4r6 = new C4r6(abstractC44830L7m3);
        C4r7 c4r7 = new C4r7(abstractC44830L7m3);
        C4r8 c4r8 = new C4r8(abstractC44830L7m3);
        Object systemService = c102614qg.A00.getSystemService("connectivity");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            throw C0RU.createAndThrow();
        }
        this.A00 = AbstractC061004r.A0C(new OXT[]{c102824r2, c102834r3, c102844r4, c102854r5, c4r6, c4r7, c4r8, new C4r9((ConnectivityManager) systemService)});
    }
}
