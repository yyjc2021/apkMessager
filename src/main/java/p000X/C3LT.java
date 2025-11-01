package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.3LT */
/* loaded from: classes2.dex */
public final class C3LT {
    public final List A03;
    public Map A02 = null;
    public Map A01 = null;
    public Map A00 = null;

    public C3LT(List list) {
        this.A03 = Collections.unmodifiableList(AnonymousClass001.A0v(list));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.3LT) */
    public static synchronized Map A00(C3LT c3lt) {
        Map map;
        synchronized (c3lt) {
            if (c3lt.A00 == null) {
                c3lt.A00 = AnonymousClass001.A0w();
                List list = c3lt.A03;
                Iterator it = list.iterator();
                int i = -1;
                int i2 = -1;
                int i3 = -1;
                while (it.hasNext()) {
                    i2++;
                    int i4 = ((C78023jr) it.next()).A02;
                    if (i4 != i) {
                        if (i >= 0) {
                            Map map2 = c3lt.A00;
                            Integer numValueOf = Integer.valueOf(i);
                            C3B4 c3b4 = new C3B4();
                            c3b4.A00 = i3;
                            c3b4.A01 = i2;
                            map2.put(numValueOf, c3b4);
                        }
                        i = i4;
                        i3 = i2;
                    }
                }
                if (i >= 0) {
                    Map map3 = c3lt.A00;
                    Integer numValueOf2 = Integer.valueOf(i);
                    int size = list.size();
                    C3B4 c3b42 = new C3B4();
                    c3b42.A00 = i3;
                    c3b42.A01 = size;
                    map3.put(numValueOf2, c3b42);
                }
            }
            c3lt.A03.size();
            c3lt.A00.size();
            map = c3lt.A00;
        }
        return map;
    }

    @NeverInline
    public List A01(int i) {
        C3B4 c3b4 = (C3B4) A00(this).get(Integer.valueOf(i));
        return c3b4 != null ? this.A03.subList(c3b4.A00, c3b4.A01) : Collections.emptyList();
    }

    public synchronized Map A02() {
        if (this.A02 == null) {
            this.A02 = AnonymousClass001.A0w();
            for (C78023jr c78023jr : this.A03) {
                C18N.A1N(c78023jr.A00, this.A02, c78023jr.A02);
            }
        }
        return this.A02;
    }
}
