package p000X;

/* renamed from: X.2bO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC54242bO {
    public static final void A00(int i, int i2, int i3, int i4, int i5) {
        boolean z = i4 >= 0;
        Integer numValueOf = Integer.valueOf(i4);
        Object[] objArr = {numValueOf};
        String str = "count (%d) ! >= 0";
        if (z) {
            z = i >= 0;
            Integer numValueOf2 = Integer.valueOf(i);
            objArr = new Object[]{numValueOf2};
            str = "offset (%d) ! >= 0";
            if (z) {
                Integer numValueOf3 = Integer.valueOf(i3);
                z = i + i4 <= i5;
                objArr = new Object[]{numValueOf2, numValueOf, Integer.valueOf(i5)};
                str = "offset (%d) + count (%d) ! <= %d";
                if (z) {
                    z = i3 + i4 <= i2;
                    objArr = new Object[]{numValueOf3, numValueOf, Integer.valueOf(i2)};
                    str = "otherOffset (%d) + count (%d) ! <= %d";
                    if (z) {
                        return;
                    }
                }
            }
        }
        C0CO.A07(z, str, objArr);
        throw C0RU.createAndThrow();
    }
}
