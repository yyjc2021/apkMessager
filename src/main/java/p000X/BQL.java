package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BQL extends C0JW {
    public CJH A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public List A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQL) {
                BQL bql = (BQL) obj;
                if (!C24750yX.areEqual(this.A02, bql.A02) || !C24750yX.areEqual(this.A01, bql.A01) || !C24750yX.areEqual(this.A03, bql.A03) || !C24750yX.areEqual(this.A05, bql.A05) || !C24750yX.areEqual(this.A04, bql.A04) || this.A06 != bql.A06 || this.A00 != bql.A00 || this.A07 != bql.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02))))), this.A06)), this.A07);
    }
}
