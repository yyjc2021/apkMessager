package p000X;

import java.util.Arrays;

/* renamed from: X.2aI */
/* loaded from: classes2.dex */
public final class C53682aI {
    public final int A00;
    public final EnumC79023lq A01;
    public final C4AX A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public C53682aI(C79003lo c79003lo) {
        this.A06 = c79003lo.A08;
        this.A01 = c79003lo.A01;
        this.A03 = c79003lo.A06;
        this.A05 = c79003lo.A03;
        this.A04 = c79003lo.A07;
        this.A08 = c79003lo.A05;
        this.A00 = c79003lo.A00;
        this.A07 = c79003lo.A04;
        this.A02 = c79003lo.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C53682aI c53682aI = (C53682aI) obj;
                if (this.A08 != c53682aI.A08 || this.A00 != c53682aI.A00 || this.A07 != c53682aI.A07 || this.A01 != c53682aI.A01 || !C24750yX.areEqual(this.A06, c53682aI.A06) || !C24750yX.areEqual(this.A03, c53682aI.A03) || !C24750yX.areEqual(this.A04, c53682aI.A04) || !C24750yX.areEqual(this.A05, c53682aI.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{C18N.A0g(), Boolean.valueOf(this.A08), Integer.valueOf(this.A00), Boolean.valueOf(this.A07), this.A01, this.A06, this.A03, this.A04, this.A05});
    }
}
