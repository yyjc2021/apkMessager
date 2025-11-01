package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: X.5dD */
/* loaded from: classes4.dex */
public final class C116155dD {
    public final List A00;

    public C116155dD(List list) {
        this.A00 = AbstractC12100Xa.A0s(list, new C64622wJ(1));
    }

    public static final C116155dD A00(String str) {
        ArrayList arrayList;
        Iterator it;
        String strA0w;
        C24750yX.A0G(str, 0);
        try {
            List listA0M = AbstractC18130li.A0M(str, new char[]{';'}, 0);
            arrayList = new ArrayList(AnonymousClass177.A1Q(listA0M, 10));
            it = listA0M.iterator();
        } catch (Throwable unused) {
        }
        while (it.hasNext()) {
            List listA0M2 = AbstractC18130li.A0M((String) it.next(), new char[]{','}, 0);
            int size = listA0M2.size();
            if (2 > size || size >= 5) {
                return new C116155dD(C24750yX.A07(new C116165dE(true, 0.0d, 1.0d, 1.0d)));
            }
            arrayList.add(new C116165dE((listA0M2.size() <= 3 || (strA0w = C18N.A0w(listA0M2, 3)) == null) ? false : strA0w.equalsIgnoreCase("d"), Double.parseDouble((String) listA0M2.get(0)), Double.parseDouble((String) listA0M2.get(1)), listA0M2.size() > 2 ? Double.parseDouble((String) listA0M2.get(2)) : 1.0d));
        }
        return new C116155dD(arrayList);
    }

    public final double A01() {
        Iterator it = this.A00.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dMax = ((C116165dE) it.next()).A02;
        while (it.hasNext()) {
            dMax = Math.max(dMax, ((C116165dE) it.next()).A02);
        }
        return dMax;
    }

    public final double A02(double d) {
        List list = this.A00;
        int iA1C = AbstractC16250gj.A1C(list, new S1O(Double.valueOf(d), 3), list.size());
        if (iA1C < 0 && (-iA1C) - 1 != 0) {
            if (iA1C != list.size()) {
                C116165dE c116165dE = (C116165dE) list.get(iA1C - 1);
                C116165dE c116165dE2 = (C116165dE) list.get(iA1C);
                double d2 = c116165dE.A01;
                double d3 = (d - d2) / (c116165dE2.A01 - d2);
                if (c116165dE.A03) {
                    double d4 = c116165dE.A02;
                    return d4 + ((c116165dE2.A02 - d4) * StrictMath.pow(d3, c116165dE.A00));
                }
                double d5 = c116165dE2.A02;
                return d5 - ((d5 - c116165dE.A02) * StrictMath.pow(1.0d - d3, c116165dE.A00));
            }
            iA1C = AnonymousClass001.A05(list);
        }
        return ((C116165dE) list.get(iA1C)).A02;
    }
}
