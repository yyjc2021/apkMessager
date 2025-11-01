package p000X;

import java.util.Arrays;

/* renamed from: X.14O */
/* loaded from: classes.dex */
public abstract class C14O extends C10M {
    public static final void A0N(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        C24750yX.A0G(iArr, 0);
        C24750yX.A0G(iArr2, 1);
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static final void A0O(Object[] objArr, int i, int i2) {
        C24750yX.A0G(objArr, 0);
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    public static final void A0P(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        C24750yX.A0G(objArr, 0);
        C24750yX.A0G(objArr2, 1);
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static final byte[] A0Q(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        C10H.A0L(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        C24750yX.A0C(bArrCopyOfRange);
        return bArrCopyOfRange;
    }

    public static final Object[] A0S(Object[] objArr, int i, int i2) {
        C24750yX.A0G(objArr, 0);
        int length = objArr.length;
        if (i2 > length) {
            C10H.A0L(i2, length);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        C24750yX.A0C(objArrCopyOfRange);
        return objArrCopyOfRange;
    }

    public static final byte[] A0R(byte[] bArr, byte[] bArr2) {
        boolean zA0U = C24750yX.A0U(bArr, bArr2);
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, zA0U ? 1 : 0, bArrCopyOf, length, length2);
        if (bArrCopyOf != null) {
            return bArrCopyOf;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static final Object[] A0T(Object[] objArr, Object[] objArr2) {
        boolean zA0U = C24750yX.A0U(objArr, objArr2);
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, zA0U ? 1 : 0, objArrCopyOf, length, length2);
        C24750yX.A0F(objArrCopyOf);
        return objArrCopyOf;
    }
}
