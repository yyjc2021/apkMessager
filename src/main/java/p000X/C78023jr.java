package p000X;

/* renamed from: X.3jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78023jr {
    public String A00;
    public String A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public C78023jr(String str, String str2, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        this.A00 = str;
        this.A01 = str2;
        this.A04 = i;
        this.A02 = i2;
        this.A05 = i3;
        this.A07 = i4;
        this.A06 = i5;
        this.A08 = i6;
        this.A0A = z;
        this.A0B = z2;
        this.A03 = i7;
        this.A09 = z3;
    }

    public long A00() {
        int i = this.A06;
        int i2 = this.A02;
        return AbstractC32601aJ.A01(i, (i2 << 16) + this.A05, this.A07, this.A08, this.A0A, this.A0B);
    }
}
