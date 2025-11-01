package p000X;

import android.util.SparseArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.QNc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53537QNc {
    public SparseArray A00;
    public SparseArray A01;
    public QYK A02;

    public static R6A A00(QjH qjH, C53537QNc c53537QNc, int i) {
        SparseArray sparseArray = c53537QNc.A00;
        R6A r6a = (R6A) sparseArray.get(i);
        if (r6a == null) {
            synchronized (sparseArray) {
                r6a = (R6A) sparseArray.get(i);
                if (r6a == null) {
                    QYK qyk = c53537QNc.A02;
                    r6a = new R6A();
                    r6a.A04 = AbstractC50863Ofy.A0U();
                    r6a.A01 = qyk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    sparseArray.put(i, r6a);
                }
            }
        }
        if (!qjH.A0A.A00.contains(r6a)) {
            qjH.A03(r6a);
        }
        return r6a;
    }

    public void A01(InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM) {
        try {
            AbstractC53794QbQ.A01("sendOutputData");
            R6A r6a = (R6A) this.A00.get(0);
            if (r6a == null) {
                this.A02.A00(PhV.A0B);
            } else if (interfaceC56016RuM != null) {
                interfaceC56016RuM.B3q();
                InterfaceC55999Ru2 interfaceC55999Ru2A00 = R6A.A00(r6a, interfaceC55999Ru2);
                InterfaceC55992Rtt interfaceC55992RttA01 = r6a.A02.A01();
                if (r6a.A03 == null) {
                    R69 r69 = new R69(r6a.A01);
                    r6a.A03 = r69;
                    r69.AAP(interfaceC55992RttA01);
                }
                r6a.A03.A00(interfaceC55992RttA01, interfaceC55999Ru2A00, interfaceC56016RuM);
            } else {
                r6a.A02(interfaceC55999Ru2);
            }
        } finally {
            AbstractC53794QbQ.A00();
        }
    }
}
