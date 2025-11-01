package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.BRg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23929BRg extends C0JW {

    /* renamed from: $t */
    public final int f1062$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;

    public C23929BRg(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f1062$t = i6;
        this.A03 = i;
        if (i6 != 0) {
            this.A01 = i2;
            this.A02 = i3;
            this.A00 = i4;
            this.A04 = i5;
            return;
        }
        this.A02 = i2;
        this.A04 = i3;
        this.A00 = i4;
        this.A01 = i5;
    }

    public boolean equals(Object obj) {
        if (1 - this.f1062$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23929BRg)) {
            return false;
        }
        C23929BRg c23929BRg = (C23929BRg) obj;
        return c23929BRg.f1062$t == 1 && this.A03 == c23929BRg.A03 && this.A01 == c23929BRg.A01 && this.A02 == c23929BRg.A02 && this.A00 == c23929BRg.A00 && this.A04 == c23929BRg.A04;
    }

    public int hashCode() {
        return 1 - this.f1062$t != 0 ? super.hashCode() : (((((((this.A03 * 31) + this.A01) * 31) + this.A02) * 31) + this.A00) * 31) + this.A04;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C23929BRg(int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4, i, 1);
        this.f1062$t = 1;
    }
}
