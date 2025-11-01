package p000X;

/* renamed from: X.Lqb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46112Lqb extends C0JW {
    public static final C46112Lqb A05 = new C46112Lqb("", 0.0d, 0, 0, 0);
    public final double A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final String A04;

    public C46112Lqb(String str, double d, int i, int i2, int i3) {
        C24750yX.A0G(str, 1);
        this.A04 = str;
        this.A02 = i;
        this.A00 = d;
        this.A03 = i2;
        this.A01 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46112Lqb) {
                C46112Lqb c46112Lqb = (C46112Lqb) obj;
                if (!C24750yX.areEqual(this.A04, c46112Lqb.A04) || this.A02 != c46112Lqb.A02 || Double.compare(this.A00, c46112Lqb.A00) != 0 || this.A03 != c46112Lqb.A03 || this.A01 != c46112Lqb.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC93734aB.A03(this.A04) + this.A02) * 31) + AbstractC123145qx.A00(this.A00)) * 31) + this.A03) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OdinEntity(text=");
        sbA0k.append(this.A04);
        sbA0k.append(", label=");
        sbA0k.append(this.A02);
        sbA0k.append(", confidence=");
        sbA0k.append(this.A00);
        sbA0k.append(", startIndex=");
        sbA0k.append(this.A03);
        sbA0k.append(", endIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
