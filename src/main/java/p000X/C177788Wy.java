package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8Wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177788Wy {
    public final List A00;
    public final List A01;

    public C177788Wy(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue <= 100) {
                arrayList.add(obj);
            }
        }
        this.A01 = AbstractC12100Xa.A0l(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            int iIntValue2 = ((Number) obj2).intValue();
            if (iIntValue2 >= 0 && iIntValue2 <= 100) {
                arrayList2.add(obj2);
            }
        }
        this.A00 = AbstractC12100Xa.A0l(arrayList2);
    }
}
