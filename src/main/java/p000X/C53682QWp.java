package p000X;

import java.util.List;

/* renamed from: X.QWp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53682QWp {
    public static final List A03 = AnonymousClass001.A0t();
    public Object A00;
    public C53682QWp A01;
    public C52823Pu2 A02;

    public static C53682QWp A00(Object obj, C52823Pu2 c52823Pu2) {
        List list = A03;
        synchronized (list) {
            int size = list.size();
            if (size <= 0) {
                C53682QWp c53682QWp = new C53682QWp();
                c53682QWp.A00 = obj;
                c53682QWp.A02 = c52823Pu2;
                return c53682QWp;
            }
            C53682QWp c53682QWp2 = (C53682QWp) list.remove(size - 1);
            c53682QWp2.A00 = obj;
            c53682QWp2.A02 = c52823Pu2;
            c53682QWp2.A01 = null;
            return c53682QWp2;
        }
    }
}
