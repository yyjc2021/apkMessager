package p000X;

import android.text.SpannableString;
import java.util.List;

/* loaded from: classes6.dex */
public final class BRN extends C0JW {
    public SpannableString A00;
    public String A01;
    public String A02;
    public List A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public static BRN A00(String str, String str2, boolean z, boolean z2, boolean z3) {
        BRN brn = new BRN();
        brn.A02 = str;
        brn.A01 = str2;
        brn.A08 = z;
        brn.A06 = z2;
        brn.A07 = z3;
        return brn;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRN) {
                BRN brn = (BRN) obj;
                if (!C24750yX.areEqual(this.A02, brn.A02) || !C24750yX.areEqual(this.A01, brn.A01) || this.A08 != brn.A08 || this.A06 != brn.A06 || this.A07 != brn.A07 || this.A0B != brn.A0B || this.A0A != brn.A0A || this.A09 != brn.A09 || !C24750yX.areEqual(this.A00, brn.A00) || this.A05 != brn.A05 || this.A04 != brn.A04 || !C24750yX.areEqual(this.A03, brn.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)), this.A08), this.A06), this.A07), this.A0B), this.A0A), this.A09) + AnonymousClass001.A00(this.A00)) * 31, this.A05), this.A04));
    }
}
