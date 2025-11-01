package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NtP implements OWY {
    public final Set A00;
    public final C46776MPi A01;
    public final boolean A02;

    public NtP(Set set, boolean z) {
        this.A00 = set;
        this.A02 = z;
        N1f n1f = new N1f();
        n1f.A00.A01.A00 = true;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            n1f.A01(AnonymousClass001.A0h(it));
        }
        this.A01 = n1f.A00();
    }

    private final boolean A00(String str, int i, int i2) {
        int i3 = i - 1;
        boolean z = true;
        if (i3 >= 0 && i3 < str.length()) {
            z = !Character.isLetterOrDigit(str.codePointAt(i3));
        }
        boolean z2 = true;
        if (i2 >= 0 && i2 < str.length()) {
            z2 = !Character.isLetterOrDigit(str.codePointAt(i2));
        }
        return z && z2;
    }

    @Override // p000X.OWY
    public boolean ASC(String str) {
        C48151Muk c48151Muk;
        C24750yX.A0G(str, 0);
        C46819MRj c46819MRj = this.A01.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C48151Muk c48151Muk2 = c46819MRj.A00;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (c46819MRj.A01.A00) {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            Character chValueOf = Character.valueOf(cCharAt);
            while (true) {
                c48151Muk = (C48151Muk) c48151Muk2.A01.get(chValueOf);
                if (c48151Muk != null || (c48151Muk = c48151Muk2.A04) != null) {
                    break;
                }
                c48151Muk2 = c48151Muk2.A03;
            }
            c48151Muk2 = c48151Muk;
            Collection collectionEmptyList = c48151Muk.A02;
            if (collectionEmptyList == null) {
                collectionEmptyList = Collections.emptyList();
            }
            Iterator it = collectionEmptyList.iterator();
            while (it.hasNext()) {
                String str2 = ((O6H) it.next()).A00;
                int length = (i - str2.length()) + 1;
                C50397OQh c50397OQh = new C50397OQh();
                c50397OQh.A01 = length;
                ((OJZ) c50397OQh).A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c50397OQh.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c50397OQh);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            C50397OQh c50397OQh2 = (C50397OQh) it2.next();
            int i2 = c50397OQh2.A01;
            int i3 = ((OJZ) c50397OQh2).A00;
            String str3 = c50397OQh2.A00;
            C50396OQg c50396OQg = new C50396OQg();
            c50396OQg.A01 = i2;
            ((OJZ) c50396OQg).A00 = i3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c50396OQg.A00 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t2.add(c50396OQg);
        }
        boolean z = this.A02;
        boolean zIsEmpty = arrayListA0t2.isEmpty();
        if (z) {
            if (zIsEmpty) {
                return true;
            }
            Iterator it3 = arrayListA0t2.iterator();
            while (it3.hasNext()) {
                OJZ ojz = (OJZ) it3.next();
                if (A00(str, ojz.A01, ojz.A00 + 1)) {
                }
            }
            return true;
        }
        if (!zIsEmpty) {
            Iterator it4 = arrayListA0t2.iterator();
            while (it4.hasNext()) {
                OJZ ojz2 = (OJZ) it4.next();
                if (A00(str, ojz2.A01, ojz2.A00 + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.OWY
    public /* synthetic */ boolean ASF(List list) {
        return AbstractC47257Mf6.A00(this, list);
    }
}
