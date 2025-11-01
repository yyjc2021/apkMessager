package p000X;

import java.util.ArrayList;

/* renamed from: X.BQa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23897BQa extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public ArrayList A0A;
    public boolean A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23897BQa) {
                C23897BQa c23897BQa = (C23897BQa) obj;
                if (this.A04 != c23897BQa.A04 || this.A03 != c23897BQa.A03 || this.A00 != c23897BQa.A00 || !C24750yX.areEqual(this.A07, c23897BQa.A07) || this.A05 != c23897BQa.A05 || !C24750yX.areEqual(this.A09, c23897BQa.A09) || !C24750yX.areEqual(this.A08, c23897BQa.A08) || this.A02 != c23897BQa.A02 || this.A01 != c23897BQa.A01 || !C24750yX.areEqual(this.A06, c23897BQa.A06) || !C24750yX.areEqual(this.A0A, c23897BQa.A0A) || this.A0B != c23897BQa.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A0A, AnonymousClass001.A04(this.A06, (((AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A09, (AnonymousClass001.A04(this.A07, ((((this.A04 * 31) + this.A03) * 31) + this.A00) * 31) + this.A05) * 31)) + this.A02) * 31) + this.A01) * 31)), this.A0B);
    }
}
