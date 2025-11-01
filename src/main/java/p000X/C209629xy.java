package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.9xy */
/* loaded from: classes5.dex */
public final class C209629xy {
    public static volatile EnumC32517FNt A08;
    public final int A00;
    public final FOQ A01;
    public final FOP A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final Set A07;

    public C209629xy(FOQ foq, FOP fop, String str, String str2, String str3, String str4, Set set, int i) {
        this.A00 = i;
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = str4;
        this.A01 = foq;
        this.A02 = fop;
        this.A07 = Collections.unmodifiableSet(set);
    }

    public EnumC32517FNt A00() {
        if (this.A07.contains("creationVersion")) {
            return null;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = EnumC32517FNt.SINGLE_STEP;
                }
            }
        }
        return A08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C209629xy) {
                C209629xy c209629xy = (C209629xy) obj;
                if (A00() != c209629xy.A00() || this.A00 != c209629xy.A00 || !C24750yX.areEqual(this.A03, c209629xy.A03) || !C24750yX.areEqual(this.A04, c209629xy.A04) || !C24750yX.areEqual(this.A05, c209629xy.A05) || !C24750yX.areEqual(this.A06, c209629xy.A06) || this.A01 != c209629xy.A01 || this.A02 != c209629xy.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, ((AbstractC165647oU.A08(A00()) + 31) * 31) + this.A00)))) * 31) + AbstractC165647oU.A08(this.A01);
        FOP fop = this.A02;
        return (iA04 * 31) + (fop != null ? fop.ordinal() : -1);
    }
}
