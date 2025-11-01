package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.R7t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54486R7t implements InterfaceC55699Rn0 {
    @Override // p000X.InterfaceC55699Rn0
    public int[] B70(List list) {
        int iA0G;
        Iterator it = list.iterator();
        int[] iArr = null;
        int i = Integer.MAX_VALUE;
        while (it.hasNext()) {
            int[] iArr2 = (int[]) it.next();
            if (iArr2[1] >= 30000 && (iA0G = AbstractC50863Ofy.A0G(iArr2)) < i) {
                iArr = iArr2;
                i = iA0G;
            }
        }
        return iArr == null ? (int[]) AbstractC50864Ofz.A0z(list) : iArr;
    }
}
