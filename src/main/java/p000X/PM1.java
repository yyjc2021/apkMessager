package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PM1 extends RDS {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.QlN] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.PM6, X.PM9, X.QlN] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.PM7] */
    @Override // p000X.InterfaceC55746Rnq
    public QOF ATx(QOF qof) {
        ?? A02;
        if (qof == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = qof.A03.iterator();
        while (it.hasNext()) {
            QXX qxxA0Z = AbstractC50863Ofy.A0Z(it);
            if (qxxA0Z == null || qxxA0Z.A05 != 2) {
                arrayListA0t.add(qxxA0Z);
            } else {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it2 = qxxA0Z.A0D.iterator();
                while (it2.hasNext()) {
                    AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it2);
                    long j = abstractC54000QlNA0b.A02;
                    C132756Mc c132756Mc = abstractC54000QlNA0b.A03;
                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
                    C6PC c6pc = new C6PC(C6PB.A00(c132756Mc));
                    c6pc.A0B = false;
                    c6pc.A0A = false;
                    c133136NoA0N.A0T = new C6PB(c6pc);
                    C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
                    List list = abstractC54000QlNA0b.A05;
                    AbstractC52556PpP abstractC52556PpP = abstractC54000QlNA0b instanceof PM8 ? ((PM8) abstractC54000QlNA0b).A03 : abstractC54000QlNA0b instanceof PM9 ? ((PM9) abstractC54000QlNA0b).A00 : null;
                    List list2 = abstractC54000QlNA0b.A07;
                    List list3 = abstractC54000QlNA0b.A06;
                    List list4 = abstractC54000QlNA0b.A08;
                    String strA07 = abstractC54000QlNA0b.A07();
                    String strA06 = abstractC54000QlNA0b.A06();
                    if (abstractC52556PpP instanceof PMC) {
                        A02 = new PM7(c132756McA0O, (PMC) abstractC52556PpP, strA07, strA06, list, list2, list3, list4, j);
                    } else if (abstractC52556PpP instanceof PMD) {
                        PMD pmd = (PMD) abstractC52556PpP;
                        A02 = new PM6(c132756McA0O, pmd, list, list2, list3, list4, j);
                        A02.A00 = pmd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A02.A00 = AbstractC51090Ojr.A00(c132756McA0O.A0Z, j, c132756McA0O.A0Y);
                        A02.A01 = strA07;
                    } else {
                        A02 = AbstractC54000QlN.A02(c132756McA0O, abstractC52556PpP, AbstractC51090Ojr.A00(c132756McA0O.A0Z, j, c132756McA0O.A0Y), list, list2, list3, list4, j);
                    }
                    arrayListA0t2.add(A02);
                }
                RDS.A02(qxxA0Z, arrayListA0t, arrayListA0t2);
            }
        }
        return RDS.A00(qof, arrayListA0t);
    }
}
