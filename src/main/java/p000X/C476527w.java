package p000X;

/* renamed from: X.27w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C476527w {
    public int A00;
    public int[] A01 = new int[10];

    public void A00(int i) {
        int i2 = this.A00;
        int[] iArr = this.A01;
        int length = iArr.length;
        if (i2 >= length) {
            int[] iArr2 = new int[length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.A01 = iArr2;
            iArr = iArr2;
        }
        int i3 = this.A00;
        this.A00 = i3 + 1;
        iArr[i3] = i;
    }
}
