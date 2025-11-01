package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class PM2 extends RDS {
    @Override // p000X.InterfaceC55746Rnq
    public QOF ATx(QOF qof) {
        int i;
        if (qof == null) {
            return null;
        }
        List list = qof.A03;
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            QXX qxxA0Z = AbstractC50863Ofy.A0Z(it);
            if (qxxA0Z != null && qxxA0Z.A05 == 2) {
                i2++;
            }
        }
        if (i2 != 2) {
            return qof;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = list.iterator();
        boolean z = true;
        while (it2.hasNext()) {
            QXX qxxA0Z2 = AbstractC50863Ofy.A0Z(it2);
            if (qxxA0Z2 == null || (i = qxxA0Z2.A05) != 2) {
                arrayListA0t.add(qxxA0Z2);
            } else {
                List list2 = qxxA0Z2.A0D;
                int size = (list2.size() + 1) / 2;
                ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
                Collections.sort(arrayListA0v, new C50913Ogt(20));
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                if (z) {
                    for (int i3 = 0; i3 < arrayListA0v.size() && i3 < size; i3++) {
                        arrayListA0t2.add(arrayListA0v.get(i3));
                    }
                    z = false;
                } else {
                    int size2 = arrayListA0v.size();
                    for (int iMin = size2 - Math.min(size2, size); iMin < arrayListA0v.size(); iMin++) {
                        arrayListA0t2.add(arrayListA0v.get(iMin));
                    }
                }
                if (!arrayListA0t2.isEmpty()) {
                    int i4 = qxxA0Z2.A04;
                    List list3 = qxxA0Z2.A0B;
                    List list4 = qxxA0Z2.A0C;
                    List list5 = qxxA0Z2.A0E;
                    String str = qxxA0Z2.A09;
                    String str2 = qxxA0Z2.A0A;
                    String str3 = qxxA0Z2.A08;
                    boolean z2 = qxxA0Z2.A0F;
                    boolean z3 = qxxA0Z2.A0G;
                    arrayListA0t.add(new QXX(str, str2, str3, qxxA0Z2.A07, qxxA0Z2.A06, arrayListA0t2, list3, list4, list5, qxxA0Z2.A01, qxxA0Z2.A00, i4, i, qxxA0Z2.A03, qxxA0Z2.A02, z2, z3));
                }
            }
        }
        return RDS.A00(qof, arrayListA0t);
    }
}
