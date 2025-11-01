package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.3Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C68713Cs {
    public long A00;
    public EnumC32488FMg A01;
    public C31275Ejv A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C68713Cs) {
                C68713Cs c68713Cs = (C68713Cs) obj;
                if (this.A00 != c68713Cs.A00 || !C24750yX.areEqual(this.A03, c68713Cs.A03) || !C24750yX.areEqual(this.A05, c68713Cs.A05) || this.A07 != c68713Cs.A07 || this.A08 != c68713Cs.A08 || this.A09 != c68713Cs.A09 || this.A0A != c68713Cs.A0A || this.A0B != c68713Cs.A0B || !C24750yX.areEqual(this.A02, c68713Cs.A02) || this.A01 != c68713Cs.A01 || !C24750yX.areEqual(this.A06, c68713Cs.A06) || !C24750yX.areEqual(this.A04, c68713Cs.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A03, C18O.A00(this.A00) + 31)), this.A07), this.A08), this.A09), this.A0A), this.A0B));
        EnumC32488FMg enumC32488FMg = this.A01;
        return C2N6.A04(this.A04, C2N6.A04(this.A06, (iA04 * 31) + (enumC32488FMg == null ? -1 : enumC32488FMg.ordinal())));
    }
}
