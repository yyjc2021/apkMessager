package p000X;

/* renamed from: X.42K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42K {
    public int A00;
    public final C02P A01;
    public final C273418w A02;
    public final C02P[] A03;
    public final C0M4[] A04;
    public final Integer[] A05;
    public final boolean[] A06;
    public final boolean[] A07;

    public C42K(C02P c02p, C02P[] c02pArr, C0M4[] c0m4Arr, Integer[] numArr, boolean[] zArr, boolean[] zArr2) {
        C24750yX.A0G(c02p, 3);
        this.A04 = c0m4Arr;
        this.A03 = c02pArr;
        this.A01 = c02p;
        this.A05 = numArr;
        this.A06 = zArr;
        this.A07 = zArr2;
        this.A02 = C273318u.A00(69103);
        this.A00 = -1;
        int length = c0m4Arr.length;
        if (length != numArr.length || length != zArr.length || length != zArr2.length || length != c02pArr.length) {
            throw AnonymousClass001.A0T("length of arrays does not match up!");
        }
    }

    public final synchronized C0M4 A00() {
        C0M4 c0m4;
        C0M4[] c0m4Arr = this.A04;
        int length = c0m4Arr.length;
        int i = this.A00;
        if (i < length) {
            while (true) {
                int i2 = i + 1;
                this.A00 = i2;
                i = i2;
                if (i2 >= length) {
                    break;
                }
                try {
                    Integer num = this.A05[i2];
                    if (num != null) {
                        boolean zA1N = AnonymousClass001.A1N(((C1A9) C273418w.A0D(this.A02)).A06(num.intValue(), this.A06[this.A00]) ? 1 : 0);
                        i2 = this.A00;
                        i = i2;
                        if (this.A07[i2] == zA1N) {
                            continue;
                        }
                    }
                    C02P c02p = this.A03[i2];
                    if (c02p == this.A01 || c02p == null) {
                        break;
                    }
                } finally {
                }
            }
        }
        c0m4 = null;
        if (i < length) {
            C0M4 c0m42 = c0m4Arr[i];
            c0m4Arr[i] = null;
            c0m4 = c0m42;
        }
        return c0m4;
    }
}
