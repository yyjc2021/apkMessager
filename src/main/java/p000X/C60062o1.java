package p000X;

import java.util.Comparator;

/* renamed from: X.2o1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60062o1 implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        char c;
        char c2;
        C60152oA c60152oA = (C60152oA) obj;
        C60152oA c60152oA2 = (C60152oA) obj2;
        boolean z = c60152oA.A05;
        boolean z2 = c60152oA2.A05;
        if (z != z2) {
            if (z) {
                return -1;
            }
            if (z2) {
                return 1;
            }
        }
        int iIntValue = c60152oA.A02.intValue();
        if (iIntValue != 1) {
            c = 2;
            if (iIntValue != 4) {
                c = 3;
                if (iIntValue != 3) {
                    c = '\uffff';
                }
            }
        } else {
            c = 0;
        }
        int iIntValue2 = c60152oA2.A02.intValue();
        if (iIntValue2 != 1) {
            c2 = 2;
            if (iIntValue2 != 4) {
                c2 = 3;
                if (iIntValue2 != 3) {
                    c2 = '\uffff';
                }
            }
        } else {
            c2 = 0;
        }
        if (c >= c2) {
            return c == c2 ? 0 : 1;
        }
        return -1;
    }
}
