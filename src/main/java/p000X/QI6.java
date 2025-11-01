package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QI6 {
    public int A00;
    public String A01;

    public static QI6 A00(C6OJ c6oj) {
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
        QI6 qi6 = new QI6();
        qi6.A00 = i;
        qi6.A01 = strA0r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qi6;
    }
}
