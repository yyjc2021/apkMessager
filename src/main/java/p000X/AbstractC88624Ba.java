package p000X;

/* renamed from: X.4Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC88624Ba extends C47T {
    public final int A00;
    public final int[] A01;

    public AbstractC88624Ba(int[] iArr, int i) {
        this.A01 = iArr;
        this.A00 = i;
    }

    public final int A00(CharSequence charSequence, int i, int i2) {
        return A01(charSequence, this.A01, this.A00, i, i2);
    }

    public abstract int A01(CharSequence charSequence, int[] iArr, int i, int i2, int i3);

    public abstract int A02(int[] iArr, int[] iArr2, int i);
}
