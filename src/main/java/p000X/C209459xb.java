package p000X;

import java.util.Set;

/* renamed from: X.9xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209459xb {
    public static volatile Integer A07;
    public C201489hH A00;
    public EnumC198499Zg A01;
    public Integer A02;
    public String A03;
    public Set A04;
    public boolean A05;
    public boolean A06;

    private Integer A00() {
        if (this.A04.contains("state")) {
            return this.A02;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C0RG.A00;
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C209459xb) {
                C209459xb c209459xb = (C209459xb) obj;
                if (!C24750yX.areEqual(this.A00, c209459xb.A00) || !C24750yX.areEqual(this.A03, c209459xb.A03) || this.A05 != c209459xb.A05 || this.A06 != c209459xb.A06 || A00() != c209459xb.A00() || this.A01 != c209459xb.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = (C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A03(this.A00)), this.A05), this.A06) * 31) + AbstractC165647oU.A09(A00());
        EnumC198499Zg enumC198499Zg = this.A01;
        return (iA02 * 31) + (enumC198499Zg != null ? enumC198499Zg.ordinal() : -1);
    }
}
