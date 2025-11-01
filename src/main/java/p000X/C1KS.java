package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.1KS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1KS implements C4AB {
    public static C1KS A04;
    public final C1KT A01;
    public final Queue A03 = new ConcurrentLinkedQueue();
    public boolean A00 = false;
    public final List A02 = Collections.synchronizedList(new ArrayList());

    public C1KS(C1KT c1kt) {
        this.A01 = c1kt;
    }

    public static synchronized C1KS A00() {
        C1KS c1ks;
        c1ks = A04;
        if (c1ks == null) {
            c1ks = new C1KS(C1KT.A01);
            A04 = c1ks;
        }
        return c1ks;
    }

    public static void A01(C1M9 c1m9, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C4AB) it.next()).Bfi(c1m9);
        }
    }

    @Override // p000X.C4AB
    public void Bfi(C1M9 c1m9) {
        if (this.A00) {
            Set set = C1L3.A00;
            boolean zIsEmpty = set.isEmpty();
            Queue queue = this.A03;
            boolean z = queue.size() < 50;
            if (zIsEmpty || z) {
                queue.add(c1m9);
            } else {
                A01(c1m9, set);
                while (!queue.isEmpty()) {
                    C1M9 c1m92 = (C1M9) queue.poll();
                    if (c1m92 != null) {
                        A01(c1m92, set);
                    }
                }
            }
            if (c1m9.A03) {
                int i = c1m9.A00;
                if (i == 2 || i == 4) {
                    A01(c1m9, C1L3.A01);
                }
            }
        }
    }
}
