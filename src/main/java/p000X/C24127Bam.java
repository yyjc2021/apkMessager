package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bam, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24127Bam extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29453Dss.A00);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC22352AkD.A1I(c41681s6);
        C121045n7 c121045n7 = new C121045n7();
        c121045n7.A02 = new C29707Dx0(36, c2jgA00, this);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC165627oS.A0Y(AbstractC22362AkN.A0I(null, 12.0d, 0), C0RG.A01, new C29707Dx0(34, c479229a, this)), new C29707Dx0(35, c479229a, this));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2Sd c2SdA05 = C2SV.A05(c2h4A0V.A00);
        c2SdA05.A2X((C52082Sn) c2jgA00.A00());
        c2SdA05.A2a(true);
        c2SdA05.A2W(c121045n7);
        C59F c59f = new C59F();
        c59f.A08 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false);
        c59f.A01 = 3;
        c2SdA05.A2Y(c59f.ACS());
        FbUserSession fbUserSession = this.A00;
        C52082Sn c52082Sn = (C52082Sn) c2jgA00.A00();
        C24750yX.A0G(fbUserSession, 1);
        C24191Bbo c24191Bbo = new C24191Bbo();
        c24191Bbo.A00 = fbUserSession;
        c24191Bbo.A02 = c52082Sn;
        c24191Bbo.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2SdA05.A2T(c24191Bbo);
        return AbstractC165607oQ.A0Y(c2SdA05.A2N(), c41681s6, c2h4A0V, c29xA0V);
    }
}
