package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.2hL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57232hL extends C0JW {
    public long A00;
    public C2X3 A01;
    public List A02;
    public Set A03;

    public C57232hL() {
        C2X3 c2x3 = new C2X3();
        C17700kr c17700kr = C17700kr.A00;
        C18170lm c18170lm = C18170lm.A00;
        C24750yX.A0J(c17700kr, c18170lm);
        this.A01 = c2x3;
        this.A02 = c17700kr;
        this.A03 = c18170lm;
        this.A00 = Long.MAX_VALUE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public static C57232hL A00(C2X3 c2x3, List list, Set set, long j) {
        C57232hL c57232hL = new C57232hL();
        c57232hL.A01 = c2x3;
        c57232hL.A02 = list;
        c57232hL.A03 = set;
        c57232hL.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57232hL;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57232hL) {
                C57232hL c57232hL = (C57232hL) obj;
                if (!C24750yX.areEqual(this.A01, c57232hL.A01) || !C24750yX.areEqual(this.A02, c57232hL.A02) || !C24750yX.areEqual(this.A03, c57232hL.A03) || this.A00 != c57232hL.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, C18N.A06(this.A01))) + C18O.A00(this.A00);
    }
}
