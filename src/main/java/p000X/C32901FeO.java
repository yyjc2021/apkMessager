package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.FeO */
/* loaded from: classes7.dex */
public final class C32901FeO {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public C33775FvW A02;
    public C34625Gcb A03;

    public void A00(FbUserSession fbUserSession, List list) {
        ListenableFuture listenableFutureA01;
        if (this.A02 != null) {
            C34625Gcb c34625Gcb = this.A03;
            boolean zA0V = C24750yX.A0V(fbUserSession, list);
            if (list.isEmpty()) {
                listenableFutureA01 = ECH.A0o();
            } else {
                C64352vo c64352voA00 = C64352vo.A00(46);
                ImmutableList.Builder builder = ImmutableList.builder();
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((UserKey) it.next()).f3830id);
                }
                c64352voA00.A04(ECI.A0k(builder, arrayListA1R), "ids");
                C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                ECI.A1K(c84793wtA00);
                AbstractC93734aB.A1N(c84793wtA00, 303646520704038L);
                C273418w.A0G(c34625Gcb.A01);
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c84793wtA00, 303646520704038L);
                listenableFutureA01 = C2AA.A01(new H75(zA0V ? 1 : 0), c1obA02.A06(c84793wtA00));
            }
            ((C5LB) this.A00.get()).A04(new ED5(this, 8), listenableFutureA01, "load_approvals");
        }
    }
}
