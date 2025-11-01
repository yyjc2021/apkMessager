package p000X;

/* renamed from: X.5Mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111925Mj extends C111865Md {
    public transient int[] A00;
    public transient byte[][] A01;

    private Object writeReplace() {
        return new C111865Md(A0F());
    }

    @Override // p000X.C111865Md
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C111865Md)) {
                return false;
            }
            C111865Md c111865Md = (C111865Md) obj;
            int iA06 = c111865Md.A06();
            int iA062 = A06();
            if (iA06 != iA062 || !A0D(c111865Md, iA062)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.C111865Md
    public int hashCode() {
        int i = super.A00;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.A01;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr2 = bArr[i2];
            int[] iArr = this.A00;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        super.A00 = i4;
        return i4;
    }

    @Override // p000X.C111865Md
    public String toString() {
        return new C111865Md(A0F()).toString();
    }
}
