package p000X;

/* renamed from: X.83B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83B {
    public final Boolean A00;
    public final Integer A01;
    public final Integer A02;
    public final Integer A03;
    public final Long A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public C83B(C83A c83a) {
        this.A01 = c83a.A01;
        this.A04 = c83a.A04;
        this.A00 = c83a.A00;
        this.A08 = c83a.A08;
        this.A06 = c83a.A06;
        String str = c83a.A07;
        if (str == null) {
            C2N6.A07(str, "mimeType");
            throw C0RU.createAndThrow();
        }
        this.A07 = str;
        this.A02 = c83a.A02;
        this.A03 = c83a.A03;
        this.A05 = c83a.A05;
    }

    public C83B(Integer num, Integer num2, String str, boolean z) {
        this.A01 = null;
        this.A04 = null;
        this.A00 = null;
        this.A08 = z;
        this.A06 = null;
        if (str == null) {
            C2N6.A07(str, "mimeType");
            throw C0RU.createAndThrow();
        }
        this.A07 = str;
        this.A02 = num;
        this.A03 = num2;
        this.A05 = null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C83B) {
                C83B c83b = (C83B) obj;
                if (!C24750yX.areEqual(this.A01, c83b.A01) || !C24750yX.areEqual(this.A04, c83b.A04) || !C24750yX.areEqual(this.A00, c83b.A00) || this.A08 != c83b.A08 || !C24750yX.areEqual(this.A06, c83b.A06) || !C24750yX.areEqual(this.A07, c83b.A07) || !C24750yX.areEqual(this.A02, c83b.A02) || !C24750yX.areEqual(this.A03, c83b.A03) || !C24750yX.areEqual(this.A05, c83b.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02((C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A03(this.A01))) * 31) + 1237, this.A08))))));
    }
}
