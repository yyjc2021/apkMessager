package p000X;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: X.OgE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50877OgE implements Comparator {

    /* renamed from: $t */
    public final int f3062$t;

    public C50877OgE(int i) {
        this.f3062$t = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3062$t) {
            case 0:
                AbstractC40221pF abstractC40221pF = C6LD.A08;
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                if (iIntValue == -1) {
                    return iIntValue2 != -1 ? -1 : 0;
                }
                if (iIntValue2 != -1) {
                    return iIntValue - iIntValue2;
                }
                return 1;
            case 1:
                AbstractC40221pF abstractC40221pF2 = C6LD.A08;
                return 0;
            case 2:
                List list = (List) obj;
                List list2 = (List) obj2;
                return AbstractC119365jy.A00.A03(Collections.max(list, new C50913Ogt(4)), Collections.max(list2, new C50913Ogt(4)), new C50913Ogt(4)).A01(list.size(), list2.size()).A03(Collections.max(list, new C50913Ogt(5)), Collections.max(list2, new C50913Ogt(5)), new C50913Ogt(5)).A00();
            case 3:
                return ((Thread) obj).getName().compareTo(((Thread) obj2).getName());
            case 4:
                int i = ((AbstractC56265RzH) obj).A04.A0P;
                int i2 = ((AbstractC56265RzH) obj2).A04.A0P;
                if (i != i2) {
                    return i < i2 ? -1 : 1;
                }
                return 0;
            case 5:
                C116825eJ c116825eJ = (C116825eJ) obj;
                C116825eJ c116825eJ2 = (C116825eJ) obj2;
                long j = c116825eJ.A02;
                long j2 = c116825eJ2.A02;
                return j - j2 == 0 ? c116825eJ.compareTo(c116825eJ2) : j < j2 ? -1 : 1;
            default:
                return 0;
        }
    }
}
