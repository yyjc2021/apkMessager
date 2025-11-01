package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class SKE extends TH3 {
    public C0SJ A00;
    public InterfaceC44382Kvk A01;
    public InterfaceC44382Kvk A02;
    public Boolean A03;
    public List A04;
    public C0K4 A05;
    public InterfaceC44382Kvk[] A06;

    public final int A04() {
        if (A03()) {
            Iterator it = this.A0F.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("getTotalHeight");
            }
            Iterator it2 = this.A0F.iterator();
            if (it2.hasNext()) {
                it2.next();
                throw AnonymousClass001.A0R("getHiddenHeight");
            }
        }
        return 0;
    }

    public final void A05() {
        synchronized (this.A0D) {
            A03();
        }
        if (A03()) {
            Iterator it = this.A0E.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("getScrollAwayDistance");
            }
        }
    }
}
