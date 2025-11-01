package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gpr */
/* loaded from: classes7.dex */
public final class C35309Gpr implements HNW {

    /* renamed from: $t */
    public final int f1905$t;
    public final Object A00;

    public C35309Gpr(Object obj, int i) {
        this.f1905$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HNW
    public /* bridge */ /* synthetic */ void CD6(boolean z) throws Resources.NotFoundException {
        boolean z2;
        EVV evv;
        switch (this.f1905$t) {
            case 0:
                if (z) {
                    return;
                }
                EVh eVh = (EVh) this.A00;
                if (eVh.A03) {
                    return;
                }
                C27537Cwt c27537Cwt = (C27537Cwt) C273418w.A0D(eVh.A09);
                FbUserSession fbUserSession = eVh.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                c27537Cwt.A00(eVh.A06, fbUserSession, null, true);
                return;
            case 1:
                if (z) {
                    C32813FcY c32813FcY = (C32813FcY) this.A00;
                    c32813FcY.A02.A00(c32813FcY.A08);
                    return;
                }
                return;
            case 2:
            case 5:
            default:
                return;
            case 3:
                C32950Ffs c32950Ffs = (C32950Ffs) this.A00;
                C34446GSu c34446GSu = c32950Ffs.A03;
                C34446GSu.A03(c34446GSu, c32950Ffs.A0D.size());
                if (z) {
                    C34446GSu.A06(c34446GSu, null, !c32950Ffs.A0G);
                }
                c32950Ffs.A04.CHO(c32950Ffs.A0D, z);
                C30415EMd c30415EMd = c32950Ffs.A08;
                synchronized (c30415EMd) {
                    z2 = c30415EMd.A0R;
                }
                c32950Ffs.A0G = z2;
                return;
            case 4:
                boolean z3 = !z;
                C30230EEb c30230EEb = ((C30599EVn) this.A00).A0D;
                if (c30230EEb != null) {
                    c30230EEb.A1b(z3);
                    return;
                }
                return;
            case 6:
                if (z) {
                    C34110G5w.A00(EnumC32454FKw.SEARCH_LOADED, (C34110G5w) this.A00);
                    return;
                }
                return;
            case 7:
                if (z) {
                    return;
                }
                C34111G5x c34111G5x = (C34111G5x) this.A00;
                if (c34111G5x.A0D) {
                    return;
                }
                EVb eVb = c34111G5x.A0A;
                InterfaceC82763se interfaceC82763se = c34111G5x.A02;
                C24750yX.A0G(interfaceC82763se, 0);
                EVb.A01(interfaceC82763se, eVb, C18N.A0c(), true);
                return;
            case 8:
                if (z) {
                    return;
                }
                C32947Ffn c32947Ffn = (C32947Ffn) this.A00;
                if (c32947Ffn.A0A || (evv = c32947Ffn.A07) == null) {
                    return;
                }
                C17700kr c17700kr = C17700kr.A00;
                C24750yX.A0G(c17700kr, 1);
                ((GAw) evv.A07.getValue()).A00(c17700kr, true);
                return;
        }
    }
}
