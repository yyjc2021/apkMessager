package p000X;

/* renamed from: X.6LS */
/* loaded from: classes4.dex */
public final class C6LS {
    public int A00;
    public long A01;
    public long A02;
    public C6LT A03 = C6LT.A01;
    public Object A04;
    public Object A05;
    public boolean A06;

    public int A00(int i) {
        int i2;
        C6LU c6luA00 = this.A03.A00(i);
        int i3 = -1;
        do {
            i3++;
            int[] iArr = c6luA00.A01;
            if (i3 >= iArr.length || (i2 = iArr[i3]) == 0) {
                break;
            }
        } while (i2 != 1);
        return i3;
    }

    public long A01(int i, int i2) {
        C6LU c6luA00 = this.A03.A00(i);
        if (c6luA00.A00 != -1) {
            return c6luA00.A02[i2];
        }
        return -9223372036854775807L;
    }

    public void A02(Object obj, Object obj2, long j, long j2) {
        C6LT c6lt = C6LT.A01;
        this.A04 = obj;
        this.A05 = obj2;
        this.A00 = 0;
        this.A01 = j;
        this.A02 = j2;
        this.A03 = c6lt;
        this.A06 = false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass().equals(obj.getClass())) {
                C6LS c6ls = (C6LS) obj;
                if (!AbstractC57752iI.A00(this.A04, c6ls.A04) || !AbstractC57752iI.A00(this.A05, c6ls.A05) || this.A00 != c6ls.A00 || this.A01 != c6ls.A01 || this.A02 != c6ls.A02 || this.A06 != c6ls.A06 || !AbstractC57752iI.A00(this.A03, c6ls.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, (AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A01, (((((217 + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A05)) * 31) + this.A00) * 31)) + (this.A06 ? 1 : 0)) * 31);
    }
}
