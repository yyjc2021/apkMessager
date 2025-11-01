package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class K54 implements InterfaceC89054Dg {

    /* renamed from: $t */
    public final int f2364$t;
    public final Object A00;

    public K54(Object obj, int i) {
        this.f2364$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC89054Dg
    public final void Cd1(boolean z) {
        if (this.f2364$t != 0) {
            AbstractC39178Ihz abstractC39178Ihz = (AbstractC39178Ihz) this.A00;
            abstractC39178Ihz.A0B = z;
            if (z) {
                return;
            }
            abstractC39178Ihz.A0o(AbstractC36439HSu.A0H(abstractC39178Ihz), false);
            return;
        }
        if (z) {
            return;
        }
        NFQ nfq = (NFQ) this.A00;
        List list = nfq.A04;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C273418w.A0E(nfq.A01).execute((Runnable) it.next());
        }
        list.clear();
    }
}
