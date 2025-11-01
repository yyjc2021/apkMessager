package p000X;

import java.util.Iterator;

/* renamed from: X.1Nt */
/* loaded from: classes2.dex */
public final class C30421Nt {
    public InterfaceC78003jp A00;
    public final C30431Nu A01 = new C30431Nu();

    public void A00() {
        C30441Nv c30441Nv;
        C30431Nu c30431Nu = this.A01;
        synchronized (c30431Nu.A02) {
            c30441Nv = c30431Nu.A01;
            c30431Nu.A00 = c30441Nv;
        }
        Iterator it = c30441Nv.iterator();
        while (it.hasNext()) {
            final C1070150w c1070150w = (C1070150w) it.next();
            c1070150w.A01.Ct3(this.A00, new Runnable() { // from class: X.3Yc
                public static final String __redex_internal_original_name = "SubscriberGroup$1";

                @Override // java.lang.Runnable
                public void run() {
                    C1070150w c1070150w2 = c1070150w;
                    if (c1070150w2.A00) {
                        return;
                    }
                    c1070150w2.A02.CWH();
                }
            });
        }
    }
}
