package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Ci4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26696Ci4 {
    public static final CWR A00;
    public static final CWR A01;
    public static final CWR A02;

    static {
        CWR cwr = new CWR();
        cwr.A01 = "({[";
        cwr.A00 = ")}]";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = cwr;
        CWR cwr2 = new CWR();
        cwr2.A01 = "*~_";
        cwr2.A00 = "*~_";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = cwr2;
        CWR[] cwrArr = {cwr, cwr2};
        CWR cwr3 = new CWR();
        String strA0Z = "";
        String strA0Z2 = "";
        int i = 0;
        do {
            CWR cwr4 = cwrArr[i];
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, cwr4.A01);
            strA0Z2 = AbstractC10760Rg.A0Z(strA0Z2, cwr4.A00);
            i++;
        } while (i < 2);
        cwr3.A01 = strA0Z;
        cwr3.A00 = strA0Z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = cwr3;
    }
}
