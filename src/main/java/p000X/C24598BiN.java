package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24598BiN extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public CharSequence A04;
    public CharSequence A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "TEXT_TRANSITION_KEY");
        AnonymousClass488 anonymousClass488 = C2IU.A07;
        c51932RwA00.A03(anonymousClass488);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "SUBTITLE_TRANSITION_KEY");
        c51932RwA002.A03(anonymousClass488);
        C2S1.A00(c479229a, AbstractC22357AkI.A0K(c51932RwA00, c51932RwA002));
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC165607oQ.A0d(null, AbstractC22358AkJ.A0n(num, iBHB)));
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2q(this.A05);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2a();
        c2heA05.A2U();
        c2heA05.A2S();
        AbstractC165617oR.A1B(c2heA05, EnumC45451zD.A04);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC93744aC.A1D(c2heA05, enumC45451zD);
        C28u c28u2 = C28u.CENTER;
        c2heA05.A1o(c28u2);
        c2heA05.A2C("TEXT_TRANSITION_KEY");
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, 0);
        c2heA0e.A2q(this.A04);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2c();
        c2heA0e.A2V();
        c2heA0e.A2S();
        AbstractC93744aC.A1D(c2heA0e, enumC45451zD);
        c2heA0e.A1o(c28u2);
        c2heA0e.A2C("SUBTITLE_TRANSITION_KEY");
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        C29X c29xA0I2 = AbstractC165637oT.A0I(AbstractC165637oT.A0N(AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2), AbstractC22357AkI.A0c(), num, c28u2, 1), 0.0d, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i = this.A01;
        int i2 = this.A00;
        C24198Bbv c24198Bbv = new C24198Bbv();
        c24198Bbv.A02 = migColorScheme;
        c24198Bbv.A01 = i;
        c24198Bbv.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24198Bbv, c41681s62, c2h4A0V2, c2h4A0V, c29xA0I2);
        return C2H5.A0J(c41681s6, c2h4A0V, c29xA0I, c28u, null);
    }
}
