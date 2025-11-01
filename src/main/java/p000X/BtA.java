package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BtA extends C4DG {
    public float A00;
    public FbUserSession A01;
    public AbstractC90674Kz A02;
    public Function0 A03;
    public boolean A04;

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        AbstractC90674Kz abstractC90674Kz = this.A02;
        C41681s6 c41681s6 = c49352Fl.A06;
        AbstractC165607oQ.A1O(c41681s6);
        C24750yX.A0G(abstractC90674Kz, 1);
        Object objA00 = abstractC90674Kz.A00(148466);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "animation_key");
        AbstractC165607oQ.A1R(c51932RwA00, 500);
        AbstractC22352AkD.A1L(c51932RwA00);
        c51932RwA00.A01(0.0f);
        C2S1.A00(c49352Fl, c51932RwA00);
        float f = this.A00;
        DVN dvn = new DVN();
        dvn.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2G2 c2g2 = new C2G2(dvn, AbstractC22358AkJ.A0o(c49352Fl, AbstractC22358AkJ.A0p(new AFq(this), false), C22660ApM.A00(objA00, this, 40)));
        C29Y c29y = C29X.A02;
        return new C2G1(AbstractC165627oS.A0X(c41681s6, C61672qw.A00(AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0), C0RG.A0Y, f, 1), EnumC51922Rv.LOCAL, "animation_key"), c2g2);
    }
}
