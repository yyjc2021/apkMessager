package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1WJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1WJ {
    public static C1WJ A01;
    public final List A00 = new ArrayList();

    public final void A00(String str) {
        List<C1WE> listA0m;
        C24750yX.A0G(str, 0);
        List list = this.A00;
        synchronized (list) {
            listA0m = AbstractC12100Xa.A0m(list);
        }
        for (C1WE c1we : listA0m) {
            FbUserSession fbUserSession = C19p.A07;
            C1WD c1wd = c1we.A00;
            C273418w c273418w = C1WD.A05;
            C1BN.A06((InterfaceC90234Iy) C273418w.A0D(c1wd.A00));
            AbstractC22375Akb.A01(c1wd, new C22410AlA(str, c1wd, 14));
        }
    }
}
