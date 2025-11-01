package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.9xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209619xx {
    public static volatile EnumC32517FNt A07;
    public final FOS A00;
    public final EnumC32517FNt A01;
    public final FOQ A02;
    public final FOP A03;
    public final String A04;
    public final String A05;
    public final Set A06;

    public C209619xx(C209149wt c209149wt) {
        FOS fos = c209149wt.A00;
        C2N6.A07(fos, "buttonType");
        this.A00 = fos;
        this.A01 = c209149wt.A01;
        this.A04 = c209149wt.A04;
        this.A05 = c209149wt.A05;
        this.A02 = c209149wt.A02;
        this.A03 = c209149wt.A03;
        this.A06 = Collections.unmodifiableSet(c209149wt.A06);
    }

    public EnumC32517FNt A00() {
        if (this.A06.contains("creationVersion")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = EnumC32517FNt.SINGLE_STEP;
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C209619xx) {
                C209619xx c209619xx = (C209619xx) obj;
                if (this.A00 != c209619xx.A00 || A00() != c209619xx.A00() || !C24750yX.areEqual(this.A04, c209619xx.A04) || !C24750yX.areEqual(this.A05, c209619xx.A05) || this.A02 != c209619xx.A02 || this.A03 != c209619xx.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((((((C2N6.A04(this.A05, (C2N6.A04(this.A04, (((((AbstractC165647oU.A08(this.A00) + 31) * 31) + AbstractC165647oU.A08(A00())) * 31) - 1) * 31) * 31) * 31) * 31) - 1) * 31) - 1) * 31) + AbstractC165647oU.A08(this.A02)) * 31) + 1237;
        FOP fop = this.A03;
        return ((iA04 * 31) + (fop != null ? fop.ordinal() : -1)) * 31;
    }
}
