package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QE0 {
    public String A00;

    public static QE0 A00(C6OJ c6oj) {
        String str;
        int iA0B = AbstractC50863Ofy.A0B(c6oj, 2);
        int i = iA0B >> 1;
        int iA0B2 = ((c6oj.A0B() >> 3) & 31) | ((iA0B & 1) << 5);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        String strA0r = AbstractC10760Rg.A0r(str, i < 10 ? ".0" : ".", iA0B2 >= 10 ? "." : ".0", i, iA0B2);
        QE0 qe0 = new QE0();
        qe0.A00 = strA0r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qe0;
    }
}
