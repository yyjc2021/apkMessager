package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.9xR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9xR {
    public int A00;
    public int A01;
    public int A02;
    public List A03 = AnonymousClass001.A0t();

    public synchronized void A00() {
        AnonymousClass066.A07(AnonymousClass001.A1O(this.A01), "There are allocated frame buffers unaccounted for, we're leaking!");
        List list = this.A03;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((QZg) it.next()).A01();
        }
        list.clear();
        this.A00 = 0;
        this.A02 = 0;
    }

    public synchronized void A01(QZg qZg) {
        if (qZg != null) {
            List list = this.A03;
            if (!list.contains(qZg)) {
                list.add(qZg);
                this.A01--;
            }
        }
    }
}
