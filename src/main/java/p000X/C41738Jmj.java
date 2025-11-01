package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.Jmj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41738Jmj {
    public int A00;
    public final List A01 = AnonymousClass001.A0t();

    public static final void A00(C41738Jmj c41738Jmj) {
        c41738Jmj.A00 = 0;
        Iterator it = c41738Jmj.A01.iterator();
        while (it.hasNext()) {
            c41738Jmj.A00 += C18P.A08(it);
        }
    }

    public final int A01() {
        int size;
        List list = this.A01;
        synchronized (list) {
            size = list.size();
        }
        return size;
    }

    public final int A02(int i) {
        int iA06;
        List list = this.A01;
        synchronized (list) {
            iA06 = AbstractC93754aD.A06(list, i);
        }
        return iA06;
    }

    public final void A03(int i, int i2) {
        List list = this.A01;
        synchronized (list) {
            list.set(i, Integer.valueOf(i2));
            A00(this);
        }
    }
}
