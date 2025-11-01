package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.exoserviceclient.FbVpsController;

/* renamed from: X.5RV */
/* loaded from: classes4.dex */
public final class C5RV implements InterfaceC162087iA {
    public final FbVpsController A01 = (FbVpsController) C272118f.A01(49291);
    public final C273418w A00 = C273518x.A00(16422);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        C24750yX.A0C(fbUserSessionA00);
        C111465Ko c111465Ko = (C111465Ko) C1C7.A05(fbUserSessionA00, 49292);
        C05E.A01().A08();
        long jA07 = C05E.A01().A07(C0RG.A00);
        C02P c02p = c111465Ko.A00.A02;
        C02P c02p2 = C02P.A0Q;
        if (jA07 < (c02p == c02p2 ? OdexSchemeArtXdex.MIN_DISK_FREE_FOR_MIXED_MODE : C1Vd.A00(C7WJ.A00, C1CO.A08(), 400) << 20)) {
            long jAkJ = (long) (c02p == c02p2 ? 604800.0d : ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37156045545865453L));
            C24750yX.A0C(c51k.A00());
            C273418w.A0E(this.A00).execute(new RRT(this, jAkJ));
        }
        return true;
    }
}
