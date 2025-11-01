package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class J8U {
    public C40293J8o A00;
    public Integer A01;
    public WeakReference A02;

    public void A00() {
        C42018Jtu c42018Jtu = (C42018Jtu) this.A02.get();
        if (c42018Jtu != null) {
            c42018Jtu.A0N = AbstractC93734aB.A1C(null);
            C42018Jtu.A04(c42018Jtu, this.A01);
        }
    }

    public void A01(JS7 js7) {
        boolean z;
        int size;
        C42018Jtu c42018Jtu = (C42018Jtu) this.A02.get();
        if (c42018Jtu != null) {
            C40293J8o c40293J8o = this.A00;
            String str = c40293J8o.A08;
            if (str == null || str.isEmpty()) {
                z = false;
                size = js7.A01.size();
            } else {
                z = true;
                size = c42018Jtu.A01 + js7.A01.size();
            }
            c42018Jtu.A01 = size;
            c42018Jtu.A0L = js7.A02;
            c42018Jtu.A0N = AbstractC93734aB.A1C(AbstractC36435HSq.A0e(c40293J8o, js7));
            C42018Jtu.A03(c42018Jtu, js7, this.A01, z);
        }
    }
}
