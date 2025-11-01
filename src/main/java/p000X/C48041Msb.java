package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Msb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48041Msb {
    public C46948MXp A00;
    public Nt6 A01;
    public Map A02;

    public static final void A00(C46112Lqb c46112Lqb, C48041Msb c48041Msb, String str, List list, List list2, Set set) {
        int i = c46112Lqb.A03;
        int i2 = c46112Lqb.A01;
        String strA05 = C24750yX.A05(str, i, i2);
        int i3 = c46112Lqb.A02;
        int i4 = i3 == 0 ? -1 : (i3 - 1) / 2;
        Iterator it = list.iterator();
        double dDoubleValue = 0.0d;
        int i5 = 0;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
            i5++;
            if (i5 < 0) {
                AbstractC16250gj.A1K();
                throw C0RU.createAndThrow();
            }
        }
        C46112Lqb c46112Lqb2 = new C46112Lqb(strA05, i5 == 0 ? Double.NaN : dDoubleValue / i5, i4, i, i2);
        int i6 = c46112Lqb2.A02;
        if (i6 >= 0) {
            double d = c46112Lqb2.A00;
            Object objA0h = AbstractC93744aC.A0h(c48041Msb.A02, i6);
            if (objA0h == null) {
                objA0h = Double.valueOf(((MobileConfigUnsafeContext) c48041Msb.A01.A00).AkJ(73185903423455487L));
            }
            if (d >= ((Number) objA0h).doubleValue()) {
                if (!set.isEmpty()) {
                    Iterator it2 = C18O.A0w(c46112Lqb2.A04, " ", 0).iterator();
                    while (it2.hasNext()) {
                        if (set.contains(C24750yX.A04(AnonymousClass001.A0h(it2)))) {
                            return;
                        }
                    }
                }
                list2.add(c46112Lqb2);
            }
        }
    }
}
