package p000X;

import java.util.ArrayList;

/* renamed from: X.SmE */
/* loaded from: classes11.dex */
public abstract class AbstractC57374SmE {
    public static final int A00(ArrayList arrayList, int i, int i2) {
        int iA06 = ECF.A06(arrayList);
        int i3 = 0;
        while (i3 <= iA06) {
            int i4 = (i3 + iA06) >>> 1;
            int i5 = ((C57296Skj) arrayList.get(i4)).A00;
            if (i5 < 0) {
                i5 += i2;
            }
            int iA00 = C24750yX.A00(i5, i);
            if (iA00 < 0) {
                i3 = i4 + 1;
            } else {
                if (iA00 <= 0) {
                    return i4;
                }
                iA06 = i4 - 1;
            }
        }
        return -(i3 + 1);
    }
}
