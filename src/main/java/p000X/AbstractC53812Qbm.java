package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.Qbm */
/* loaded from: classes10.dex */
public abstract class AbstractC53812Qbm {
    public static final QNR A00(List list) {
        C24750yX.A0G(list, 0);
        C17700kr c17700kr = C17700kr.A00;
        QNR qnr = new QNR(c17700kr, c17700kr);
        if (!list.isEmpty()) {
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(list);
            while (listIteratorA0z.hasPrevious()) {
                qnr = A02((QNR) listIteratorA0z.previous(), qnr);
            }
        }
        return A01(c17700kr, qnr);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final QNR A01(List list, QNR qnr) {
        List listA07;
        List listA072;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(list);
        ArrayList arrayListA0g2 = null;
        for (Rp9 rp9 : qnr.A01) {
            if (rp9 instanceof C43265Kbu) {
                List list2 = ((C43265Kbu) rp9).A00;
                if (arrayListA0g2 != null) {
                    arrayListA0g2.addAll(list2);
                } else {
                    arrayListA0g2 = AbstractC12100Xa.A0g(list2);
                }
            } else if (rp9 instanceof C55066RZf) {
                arrayListA0g.add(rp9);
            } else {
                if (arrayListA0g2 != null) {
                    arrayListA0t.add(new C43265Kbu(arrayListA0g2));
                    arrayListA0g2 = null;
                }
                arrayListA0t.add(rp9);
            }
        }
        List list3 = qnr.A00;
        List<QNR> listA0t = AnonymousClass001.A0t();
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            QNR qnrA01 = A01(arrayListA0g, (QNR) it.next());
            if (qnrA01.A01.isEmpty()) {
                listA072 = qnrA01.A00;
                if (listA072.isEmpty()) {
                    listA072 = C24750yX.A07(qnrA01);
                }
            }
            AbstractC11850Vz.A05(listA072, listA0t);
        }
        if (listA0t.isEmpty()) {
            listA0t = C24750yX.A07(new QNR(arrayListA0g, C17700kr.A00));
        }
        if (arrayListA0g2 != null) {
            if (!(listA0t instanceof Collection) || !listA0t.isEmpty()) {
                Iterator it2 = listA0t.iterator();
                while (it2.hasNext()) {
                    Object objA0V = AbstractC12100Xa.A0V(((QNR) it2.next()).A01);
                    if (objA0V != null && (objA0V instanceof C43265Kbu)) {
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0t);
                        for (QNR qnr2 : listA0t) {
                            List listA0o = qnr2.A01;
                            Rp9 rp92 = (Rp9) AbstractC12100Xa.A0V(listA0o);
                            if (rp92 instanceof C43265Kbu) {
                                listA07 = C24750yX.A07(new C43265Kbu(AbstractC12100Xa.A0e(((C43265Kbu) rp92).A00, arrayListA0g2)));
                                listA0o = AbstractC12100Xa.A0o(listA0o, 1);
                            } else {
                                listA07 = C24750yX.A07(new C43265Kbu(arrayListA0g2));
                                if (rp92 == null) {
                                }
                                arrayListA1R.add(new QNR(listA07, qnr2.A00));
                            }
                            listA07 = AbstractC12100Xa.A0e(listA0o, listA07);
                            arrayListA1R.add(new QNR(listA07, qnr2.A00));
                        }
                        return new QNR(arrayListA0t, arrayListA1R);
                    }
                }
            }
            arrayListA0t.add(new C43265Kbu(arrayListA0g2));
        }
        return new QNR(arrayListA0t, listA0t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    public static final QNR A02(QNR qnr, QNR qnr2) {
        List listA0e;
        ?? A1R;
        List list = qnr.A00;
        if (list.isEmpty()) {
            listA0e = AbstractC12100Xa.A0e(qnr2.A01, qnr.A01);
            A1R = qnr2.A00;
        } else {
            listA0e = qnr.A01;
            A1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A1R.add(A02((QNR) it.next(), qnr2));
            }
        }
        return new QNR(listA0e, A1R);
    }
}
