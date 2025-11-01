package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QIB {
    public int A00;
    public long A01;

    public static QIB A00(C6OJ c6oj, InterfaceC56108Rw8 interfaceC56108Rw8) {
        interfaceC56108Rw8.Cgq(c6oj.A02, 0, 8);
        int iA0C = AbstractC50865Og0.A0C(c6oj, 0);
        long jA0J = c6oj.A0J();
        QIB qib = new QIB();
        qib.A00 = iA0C;
        qib.A01 = jA0J;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qib;
    }
}
