package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjq */
/* loaded from: classes6.dex */
public final class C24689Bjq extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public EnumC25968CLo A02;
    public C118315hS A03;
    public InterfaceC30126E9m A04;
    public MigColorScheme A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A05;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2)), C0RG.A01, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC22356AkH.A1F(c2h4A0V, null, migColorScheme, zA1b ? 1 : 0);
        FbUserSession fbUserSession = this.A00;
        EnumC25968CLo enumC25968CLo = this.A02;
        C118315hS c118315hS = this.A03;
        C24750yX.A0G(fbUserSession, zA1b ? 1 : 0);
        C24750yX.A0G(c118315hS, 1);
        C28181DPf c28181DPf = new C28181DPf();
        c28181DPf.A00 = fbUserSession;
        c28181DPf.A01 = c118315hS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MigColorScheme migColorScheme2 = this.A05;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i = enumC25968CLo.title;
        int i2 = enumC25968CLo.subtitle;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s64, zA1b ? 1 : 0);
        MigColorScheme migColorScheme3 = this.A05;
        c2heA05.A2p(migColorScheme3);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V3, i);
        c2heA05.A2U();
        c2heA05.A2a();
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AbstractC165617oR.A1H(c2heA05, enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        AbstractC165617oR.A1G(c2heA05, enumC45451zD2);
        c2heA05.A2D(true);
        c2heA05.A2I(true);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s64, c2h4A0V3, migColorScheme3, c2heA05, zA1b ? 1 : 0);
        AbstractC165607oQ.A1S(c2heA0Y, c2h4A0V3, i2);
        c2heA0Y.A2V();
        c2heA0Y.A2c();
        AbstractC165617oR.A1I(c2heA0Y, enumC45451zD);
        c2heA0Y.A2D(true);
        c2heA0Y.A2I(true);
        AbstractC165627oS.A1G(c2heA0Y.A2N(), c41681s63, c2h4A0V3, c2h4A0V2);
        int i3 = enumC25968CLo.footer;
        C29X c29xA0G = AbstractC22362AkN.A0G(null, AbstractC22352AkD.A00(enumC45451zD2), zA1b ? 1 : 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V4, zA1b ? 1 : 0);
        c2heA0p.A2p(this.A05);
        AbstractC165607oQ.A1S(c2heA0p, c2h4A0V4, i3);
        c2heA0p.A2V();
        c2heA0p.A2W();
        c2heA0p.A2l(C29W.A05);
        AbstractC165617oR.A1J(c2heA0p, enumC45451zD, AnonymousClass277.ALL);
        AbstractC165627oS.A1H(c2heA0p.A2N(), c41681s63, c2h4A0V4, c2h4A0V2, c29xA0G);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(C2H5.A03(c41681s62, c2h4A0V2), new BT7(new ViewOnClickListenerC27922DEv(7, c28181DPf, enumC25968CLo, this, c2h4A0V), null, AbstractC480029j.A08(c2h4A0V, enumC25968CLo.buttonTitle), null), null, enumC25968CLo.imageData, null, null, null, null, Integer.valueOf(zA1b ? 1 : 0), null, true, true), migColorScheme2, zA1b), c41681s6, c2h4A0V, c29xA0R);
    }
}
