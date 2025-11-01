package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class PM3 extends RDS {
    @Override // p000X.InterfaceC55746Rnq
    public QOF ATx(QOF qof) {
        if (qof == null) {
            return null;
        }
        List list = qof.A03;
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            QXX qxxA0Z = AbstractC50863Ofy.A0Z(it);
            if (qxxA0Z != null && qxxA0Z.A05 == 2) {
                i2++;
            }
        }
        if (i2 == 1) {
            return qof;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            QXX qxxA0Z2 = AbstractC50863Ofy.A0Z(it2);
            if (qxxA0Z2 == null || qxxA0Z2.A05 != 2) {
                arrayListA0t.add(qxxA0Z2);
            } else {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it3 = qxxA0Z2.A0D.iterator();
                int iMax = i;
                while (it3.hasNext()) {
                    AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it3);
                    int i3 = abstractC54000QlNA0b.A03.A0D;
                    if (i3 > i) {
                        arrayListA0t2.add(abstractC54000QlNA0b);
                        iMax = Math.max(iMax, i3);
                    }
                }
                RDS.A02(qxxA0Z2, arrayListA0t, arrayListA0t2);
                i = iMax;
            }
        }
        return RDS.A00(qof, arrayListA0t);
    }
}
