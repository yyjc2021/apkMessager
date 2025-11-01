package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BQX extends C0JW {
    public C23928BRf A00;
    public C23928BRf A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQX) {
                BQX bqx = (BQX) obj;
                if (!C24750yX.areEqual(this.A07, bqx.A07) || !C24750yX.areEqual(this.A04, bqx.A04) || !C24750yX.areEqual(this.A03, bqx.A03) || !C24750yX.areEqual(this.A06, bqx.A06) || !C24750yX.areEqual(this.A05, bqx.A05) || !C24750yX.areEqual(this.A02, bqx.A02) || !C24750yX.areEqual(this.A08, bqx.A08) || !C24750yX.areEqual(this.A01, bqx.A01) || !C24750yX.areEqual(this.A00, bqx.A00) || !C24750yX.areEqual(this.A09, bqx.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A09, (((((((((AnonymousClass001.A04(this.A06, (AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A07)) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00)) * 31);
    }
}
