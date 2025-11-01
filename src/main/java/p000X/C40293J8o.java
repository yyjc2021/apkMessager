package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.J8o */
/* loaded from: classes8.dex */
public final class C40293J8o {
    public int A00;
    public EnumC39902Iwl A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40293J8o) {
                C40293J8o c40293J8o = (C40293J8o) obj;
                if (!C24750yX.areEqual(this.A02, c40293J8o.A02) || !C24750yX.areEqual(this.A03, c40293J8o.A03) || this.A00 != c40293J8o.A00 || !C24750yX.areEqual(this.A06, c40293J8o.A06) || !C24750yX.areEqual(this.A04, c40293J8o.A04) || !C24750yX.areEqual(this.A07, c40293J8o.A07) || this.A05 != c40293J8o.A05 || !C24750yX.areEqual(this.A08, c40293J8o.A08) || !C24750yX.areEqual(this.A09, c40293J8o.A09) || this.A01 != c40293J8o.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A09, C2N6.A04(this.A08, (C2N6.A04(this.A07, C2N6.A04(this.A04, (C2N6.A04(this.A06, ((C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31) + this.A00) * 31) * 31 * 31) + 1237)) * 31) + AbstractC165647oU.A09(this.A05)));
        EnumC39902Iwl enumC39902Iwl = this.A01;
        return (iA04 * 31) + (enumC39902Iwl != null ? enumC39902Iwl.ordinal() : -1);
    }
}
