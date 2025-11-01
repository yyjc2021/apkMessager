package p000X;

import java.util.Collection;

/* renamed from: X.15s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC265815s {
    public static final void A01(Object[] objArr, int i, int i2) {
        C24750yX.A0G(objArr, 0);
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static final String A00(Collection collection, Object[] objArr, int i, int i2) {
        StringBuilder sbA0l = AnonymousClass001.A0l((i2 * 3) + 2);
        sbA0l.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                AnonymousClass001.A1G(sbA0l);
            }
            Object obj = objArr[i + i3];
            if (obj == collection) {
                sbA0l.append("(this Collection)");
            } else {
                sbA0l.append(obj);
            }
        }
        String strA0e = AnonymousClass001.A0e("]", sbA0l);
        C24750yX.A0C(strA0e);
        return strA0e;
    }
}
