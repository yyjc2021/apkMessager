package p000X;

import java.util.Map;

/* renamed from: X.Lph */
/* loaded from: classes9.dex */
public final class C46080Lph extends C0JW {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Map A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46080Lph) {
                C46080Lph c46080Lph = (C46080Lph) obj;
                if (!C24750yX.areEqual(this.A00, c46080Lph.A00) || !C24750yX.areEqual(this.A01, c46080Lph.A01) || !C24750yX.areEqual(this.A02, c46080Lph.A02) || !C24750yX.areEqual(this.A05, c46080Lph.A05) || !C24750yX.areEqual(this.A06, c46080Lph.A06) || !C24750yX.areEqual(this.A04, c46080Lph.A04) || !C24750yX.areEqual(this.A03, c46080Lph.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AnonymousClass001.A04(this.A04, AnonymousClass002.A03(this.A06, (((((AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A05)) * 31)));
    }
}
