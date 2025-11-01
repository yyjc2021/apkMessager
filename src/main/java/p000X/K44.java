package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class K44 implements OTQ {
    public final /* synthetic */ C40290J8l A00;

    public K44(C40290J8l c40290J8l) {
        this.A00 = c40290J8l;
    }

    @Override // p000X.OTQ
    public void Bwe(C48015Ms7 c48015Ms7) {
        C24750yX.A0G(c48015Ms7, 0);
        C40290J8l c40290J8l = this.A00;
        c40290J8l.A06 = c48015Ms7;
        synchronized (c40290J8l) {
            List list = c40290J8l.A04;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC44283Ku4) it.next()).C7D();
            }
            list.clear();
        }
    }
}
