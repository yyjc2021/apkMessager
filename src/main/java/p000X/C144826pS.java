package p000X;

import java.util.List;

/* renamed from: X.6pS */
/* loaded from: classes4.dex */
public final class C144826pS extends C0JW {
    public static final C144826pS A08 = new C144826pS(null, null, null, C17700kr.A00, 0, 0, false, false);
    public final int A00;
    public final long A01;
    public final BTS A02;
    public final Integer A03;
    public final String A04;
    public final List A05;
    public final boolean A06;
    public final boolean A07;

    public C144826pS(BTS bts, Integer num, String str, List list, int i, long j, boolean z, boolean z2) {
        this.A01 = j;
        this.A00 = i;
        this.A07 = z;
        this.A05 = list;
        this.A04 = str;
        this.A02 = bts;
        this.A03 = num;
        this.A06 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C144826pS) {
                C144826pS c144826pS = (C144826pS) obj;
                if (this.A01 != c144826pS.A01 || this.A00 != c144826pS.A00 || this.A07 != c144826pS.A07 || !C24750yX.areEqual(this.A05, c144826pS.A05) || !C24750yX.areEqual(this.A04, c144826pS.A04) || !C24750yX.areEqual(this.A02, c144826pS.A02) || !C24750yX.areEqual(this.A03, c144826pS.A03) || this.A06 != c144826pS.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((AnonymousClass002.A03(this.A05, AbstractC56782gY.A01(((C18O.A00(this.A01) * 31) + this.A00) * 31, this.A07)) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A03)) * 31, this.A06);
    }
}
