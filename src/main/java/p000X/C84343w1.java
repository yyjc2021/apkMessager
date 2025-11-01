package p000X;

import java.util.Arrays;

/* renamed from: X.3w1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84343w1 implements Comparable {
    public static int A0C = 1;
    public float A00;
    public Integer A06;
    public boolean A07;
    public int A01 = -1;
    public int A03 = -1;
    public int A04 = 0;
    public boolean A08 = false;
    public float[] A0A = new float[9];
    public float[] A09 = new float[9];
    public C84353w2[] A0B = new C84353w2[16];
    public int A02 = 0;
    public int A05 = 0;

    public C84343w1(Integer num) {
        this.A06 = num;
    }

    public void A00() {
        this.A06 = C0RG.A0Y;
        this.A04 = 0;
        this.A01 = -1;
        this.A03 = -1;
        this.A00 = 0.0f;
        this.A08 = false;
        int i = this.A02;
        for (int i2 = 0; i2 < i; i2++) {
            this.A0B[i2] = null;
        }
        this.A02 = 0;
        this.A05 = 0;
        this.A07 = false;
        Arrays.fill(this.A09, 0.0f);
    }

    public final void A01(C84353w2 c84353w2) {
        int i = 0;
        while (true) {
            int i2 = this.A02;
            if (i >= i2) {
                C84353w2[] c84353w2Arr = this.A0B;
                int length = c84353w2Arr.length;
                if (i2 >= length) {
                    c84353w2Arr = (C84353w2[]) Arrays.copyOf(c84353w2Arr, length * 2);
                    this.A0B = c84353w2Arr;
                }
                int i3 = this.A02;
                c84353w2Arr[i3] = c84353w2;
                this.A02 = i3 + 1;
                return;
            }
            if (this.A0B[i] == c84353w2) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void A02(C84353w2 c84353w2) {
        int i = this.A02;
        int i2 = 0;
        while (i2 < i) {
            C84353w2[] c84353w2Arr = this.A0B;
            if (c84353w2Arr[i2] != c84353w2) {
                i2++;
            } else {
                while (true) {
                    int i3 = i - 1;
                    if (i2 >= i3) {
                        this.A02 = i3;
                        return;
                    } else {
                        int i4 = i2 + 1;
                        c84353w2Arr[i2] = c84353w2Arr[i4];
                        i2 = i4;
                    }
                }
            }
        }
    }

    public final void A03(C84353w2 c84353w2, C84333w0 c84333w0) {
        int i = this.A02;
        for (int i2 = 0; i2 < i; i2++) {
            this.A0B[i2].A03(c84353w2, c84333w0, false);
        }
        this.A02 = 0;
    }

    public void A04(C84333w0 c84333w0, float f) {
        this.A00 = f;
        this.A08 = true;
        int i = this.A02;
        this.A03 = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.A0B[i2].A04(c84333w0, this, false);
        }
        this.A02 = 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.A01 - ((C84343w1) obj).A01;
    }

    public String toString() {
        return AbstractC10760Rg.A0V("", this.A01);
    }
}
