package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8L5 */
/* loaded from: classes5.dex */
public final class C8L5 {
    public final Set A00 = new CopyOnWriteArraySet();
    public final C0SN A01 = new C0SN(0);

    @NeverInline
    public C8L5() {
    }

    public final void A00(Set set) {
        C0SN c0sn = this.A01;
        c0sn.clear();
        c0sn.addAll(set);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C176128Kb c176128Kb = ((C98K) it.next()).A00;
            C176128Kb.A0D(c176128Kb);
            C176128Kb.A0E(c176128Kb);
        }
    }
}
