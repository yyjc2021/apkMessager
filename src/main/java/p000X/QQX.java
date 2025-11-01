package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QQX {
    public static final QQX A01;
    public Integer A00;

    static {
        Integer num = C0RG.A0O;
        C24750yX.A0G(num, 1);
        QQX qqx = new QQX();
        qqx.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = qqx;
        C24750yX.A0G(C0RG.A00, 1);
        C24750yX.A0G(C0RG.A01, 1);
        C24750yX.A0G(C0RG.A0C, 1);
        C24750yX.A0G(C0RG.A0N, 1);
        C24750yX.A0G(C0RG.A0Y, 1);
        C24750yX.A0G(C0RG.A0j, 1);
        C24750yX.A0G(C0RG.A0u, 1);
        C24750yX.A0G(C0RG.A15, 1);
        C24750yX.A0G(C0RG.A1G, 1);
        C24750yX.A0G(C0RG.A1O, 1);
        C24750yX.A0G(C0RG.A02, 1);
        C24750yX.A0G(C0RG.A03, 1);
        C24750yX.A0G(C0RG.A04, 1);
        C24750yX.A0G(C0RG.A05, 1);
        C24750yX.A0G(C0RG.A06, 1);
        C24750yX.A0G(C0RG.A07, 1);
        C24750yX.A0G(C0RG.A08, 1);
        C24750yX.A0G(C0RG.A09, 1);
        C24750yX.A0G(C0RG.A0A, 1);
        C24750yX.A0G(C0RG.A0B, 1);
        C24750yX.A0G(C0RG.A0D, 1);
        C24750yX.A0G(C0RG.A0E, 1);
        C24750yX.A0G(C0RG.A0F, 1);
        C24750yX.A0G(C0RG.A0G, 1);
        C24750yX.A0G(C0RG.A0H, 1);
        C24750yX.A0G(C0RG.A0I, 1);
        C24750yX.A0G(C0RG.A0J, 1);
        C24750yX.A0G(C0RG.A0K, 1);
        C24750yX.A0G(C0RG.A0L, 1);
        C24750yX.A0G(C0RG.A0M, 1);
        C24750yX.A0G(C0RG.A0P, 1);
        C24750yX.A0G(C0RG.A0Q, 1);
        C24750yX.A0G(C0RG.A0R, 1);
        C24750yX.A0G(C0RG.A0S, 1);
        C24750yX.A0G(C0RG.A0T, 1);
        C24750yX.A0G(C0RG.A0U, 1);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof QQX) && this.A00 == ((QQX) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18Q.A03(num, Q8N.A00(num)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("curveType=");
        sbA0k.append(Q8N.A00(this.A00));
        sbA0k.append(" numControlPoints=");
        sbA0k.append(0);
        sbA0k.append(" controlPoints=");
        return AnonymousClass001.A0e(null, sbA0k);
    }
}
