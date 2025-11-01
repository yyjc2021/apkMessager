package p000X;

/* renamed from: X.79o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1520779o {
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final Object A04;

    public C1520779o(C1520779o c1520779o) {
        this.A04 = c1520779o.A04;
        this.A00 = c1520779o.A00;
        this.A01 = c1520779o.A01;
        this.A03 = c1520779o.A03;
        this.A02 = c1520779o.A02;
    }

    public boolean A00() {
        return this.A00 != -1;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1520779o) {
                C1520779o c1520779o = (C1520779o) obj;
                if (!this.A04.equals(c1520779o.A04) || this.A00 != c1520779o.A00 || this.A01 != c1520779o.A01 || this.A03 != c1520779o.A03 || this.A02 != c1520779o.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A03(this.A04, 527) + this.A00) * 31) + this.A01) * 31) + ((int) this.A03)) * 31) + this.A02;
    }

    public C1520779o(Object obj, int i, int i2, int i3, long j) {
        this.A04 = obj;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = j;
        this.A02 = i3;
    }
}
