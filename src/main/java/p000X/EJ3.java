package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EJ3 extends C0JW {
    public static final EJ3 A04;
    public final E7F A00;
    public final HMX A01;
    public final C31743Eri A02;
    public final C31744Erj A03;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        C31743Eri c31743Eri = new C31743Eri();
        c31743Eri.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C34989Gih c34989Gih = new C34989Gih();
        C31744Erj c31744Erj = new C31744Erj();
        c31744Erj.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = new EJ3(c34989Gih, new C34991Gij(), c31743Eri, c31744Erj);
    }

    public EJ3(E7F e7f, HMX hmx, C31743Eri c31743Eri, C31744Erj c31744Erj) {
        AbstractC22363AkO.A1U(c31743Eri, e7f, c31744Erj, hmx);
        this.A02 = c31743Eri;
        this.A00 = e7f;
        this.A03 = c31744Erj;
        this.A01 = hmx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EJ3) {
                EJ3 ej3 = (EJ3) obj;
                if (!C24750yX.areEqual(this.A02, ej3.A02) || !C24750yX.areEqual(this.A00, ej3.A00) || !C24750yX.areEqual(this.A03, ej3.A03) || !C24750yX.areEqual(this.A01, ej3.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A00, C18N.A06(this.A02))));
    }
}
