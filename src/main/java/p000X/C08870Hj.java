package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08870Hj {
    public final synchronized C08860Hi A00(C4UO c4uo) {
        C08860Hi c08860Hi;
        C24750yX.A0G(c4uo, 0);
        if (C08860Hi.A00 == null) {
            C08860Hi.A00 = new C08860Hi();
            synchronized (C260613q.class) {
                if (C260613q.A00 == null) {
                    C260613q.A00 = new C260513p();
                }
            }
            Iterator it = C17700kr.A00.iterator();
            while (it.hasNext()) {
                C08860Hi.A02.add((C08880Hk) it.next());
            }
            C08880Hk c08880Hk = new C08880Hk();
            List list = C08860Hi.A02;
            list.add(c08880Hk);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((C08880Hk) it2.next()).A07(c4uo);
            }
        }
        c08860Hi = C08860Hi.A00;
        C24750yX.A0K(c08860Hi, "null cannot be cast to non-null type com.facebook.secure.deeplink.GlobalUriResolver");
        return c08860Hi;
    }
}
