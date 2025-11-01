package p000X;

/* loaded from: classes11.dex */
public final class TLU {
    public static final void A00(int[] iArr, int[] iArr2) {
        C24750yX.A0I(iArr, iArr2);
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = iArr[i] - iArr2[i];
        }
    }

    public final int A01(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length / 2;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i += iArr[i2];
        }
        return i;
    }
}
