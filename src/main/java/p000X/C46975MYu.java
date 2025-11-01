package p000X;

/* renamed from: X.MYu */
/* loaded from: classes9.dex */
public final class C46975MYu {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46975MYu) {
                C46975MYu c46975MYu = (C46975MYu) obj;
                if (!C24750yX.areEqual(this.A00, c46975MYu.A00) || !C24750yX.areEqual(this.A01, c46975MYu.A01) || !C24750yX.areEqual(this.A02, c46975MYu.A02) || !C24750yX.areEqual(this.A03, c46975MYu.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }
}
