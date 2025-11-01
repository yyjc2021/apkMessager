package p000X;

import java.util.Arrays;

/* renamed from: X.5Iv */
/* loaded from: classes4.dex */
public final class C111095Iv implements UBV {
    public int A00;
    public char[] A01;

    public C111095Iv() {
        char[] cArr;
        C111105Iw c111105Iw = C111105Iw.A02;
        synchronized (c111105Iw) {
            cArr = (char[]) c111105Iw.A01.A0U();
            if (cArr != null) {
                c111105Iw.A00 -= cArr.length;
            } else {
                cArr = null;
            }
        }
        this.A01 = cArr == null ? new char[128] : cArr;
    }

    public static final void A00(C111095Iv c111095Iv, int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = c111095Iv.A01;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i3);
            C24750yX.A0C(cArrCopyOf);
            c111095Iv.A01 = cArrCopyOf;
        }
    }

    public void A01() {
        C111105Iw c111105Iw = C111105Iw.A02;
        char[] cArr = this.A01;
        C24750yX.A0G(cArr, 0);
        synchronized (c111105Iw) {
            int length = c111105Iw.A00 + cArr.length;
            if (length < C5J3.A00) {
                c111105Iw.A00 = length;
                c111105Iw.A01.addLast(cArr);
            }
        }
    }

    @Override // p000X.UBV
    public void DM6(String str) {
        C24750yX.A0G(str, 0);
        int length = str.length();
        if (length != 0) {
            int i = this.A00;
            if (this.A01.length <= length + i) {
                A00(this, i, length);
            }
            str.getChars(0, length, this.A01, this.A00);
            this.A00 += length;
        }
    }

    public String toString() {
        return new String(this.A01, 0, this.A00);
    }
}
