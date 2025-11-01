package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Amt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22515Amt extends C1H4 {
    public static final C59H A0H;
    public final AbstractC89334Eq A00;
    public final FbUserSession A01;
    public final C273418w A02 = AbstractC165607oQ.A0M();
    public final C89744Gn A03;
    public final C89744Gn A04;
    public final C89744Gn A05;
    public final C89744Gn A06;
    public final C29X A07;
    public final InterfaceC44603KzN A08;
    public final C142496lY A09;
    public final EB8 A0A;
    public final InterfaceC30157EAr A0B;
    public final Integer A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    static {
        C59F c59f = new C59F();
        c59f.A01 = 3;
        A0H = c59f.ACS();
    }

    public C22515Amt(AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, C89744Gn c89744Gn, C89744Gn c89744Gn2, C89744Gn c89744Gn3, C89744Gn c89744Gn4, C29X c29x, InterfaceC44603KzN interfaceC44603KzN, C142496lY c142496lY, EB8 eb8, InterfaceC30157EAr interfaceC30157EAr, Integer num, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = fbUserSession;
        this.A0A = eb8;
        this.A0B = interfaceC30157EAr;
        this.A07 = c29x;
        this.A00 = abstractC89334Eq;
        this.A0D = z;
        this.A0C = num;
        this.A08 = interfaceC44603KzN;
        this.A04 = c89744Gn;
        this.A06 = c89744Gn2;
        this.A05 = c89744Gn3;
        this.A09 = c142496lY;
        this.A03 = c89744Gn4;
        this.A0F = z2;
        this.A0E = z3;
        this.A0G = z4;
    }

    @NeverInline
    public static final EEO A05(GalleryMediaItem galleryMediaItem) {
        CallerContext callerContextA0B = CallerContext.A0B("GalleryComponentSpec");
        EEO eeo = new EEO();
        eeo.A00 = callerContextA0B;
        eeo.A01 = galleryMediaItem;
        eeo.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return eeo;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC30157EAr interfaceC30157EAr;
        C24750yX.A0G(c479229a, 0);
        Float fA0o = AbstractC22355AkG.A0o();
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, fA0o);
        C45441zC c45441zCA012 = AbstractC120625mK.A01(c479229a, fA0o);
        C45441zC c45441zCA013 = AbstractC120625mK.A01(c479229a, fA0o);
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, 1.0f);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29608DvP.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29610DvR.A00);
        C873844v c873844v = (C873844v) C2J4.A00(c479229a, C29609DvQ.A00, new Object[0]);
        C26597CgM c26597CgM = new C26597CgM();
        InterfaceC30157EAr interfaceC30157EAr2 = this.A0B;
        if (interfaceC30157EAr2 instanceof C142506lZ) {
            C24750yX.A0K(interfaceC30157EAr2, "null cannot be cast to non-null type com.facebook.xapp.messaging.gallery.multipicker.service.MultipickerGalleryService");
            interfaceC30157EAr = interfaceC30157EAr2;
        } else {
            interfaceC30157EAr = null;
        }
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22393Akt(46, interfaceC30157EAr, c2jgA002));
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C187238rR(this, 38));
        C273418w c273418wA00 = C273318u.A00(83244);
        FbUserSession fbUserSession = this.A01;
        C2J4.A00(c479229a, new C22498Amc(2, c873844v, c45441zCA013, c26597CgM, this, c273418wA00, c45441zCA01, c45441zCA012, c479229a, c45441zCA0J), new Object[]{fbUserSession, c873844v});
        c873844v.A05(0, true);
        InterfaceC118555i8 interfaceC118555i8 = (InterfaceC118555i8) C2J4.A00(c479229a, C29607DvO.A00, new Object[0]);
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        AbstractC22352AkD.A1I(c41681s62);
        C22505Amj c22505Amj = new C22505Amj();
        c22505Amj.A00 = fbUserSession;
        c22505Amj.A06 = this.A0A;
        c22505Amj.A07 = interfaceC30157EAr2;
        c22505Amj.A01 = this.A04;
        C89744Gn c89744Gn = this.A06;
        if (c89744Gn == null) {
            c89744Gn = c49332FjA0b;
        }
        c22505Amj.A03 = c89744Gn;
        c22505Amj.A02 = this.A05;
        c22505Amj.A05 = this.A09;
        c22505Amj.A08 = this.A0F;
        c22505Amj.A09 = this.A0G;
        c22505Amj.A04 = new C22518Amw(function1A01, 2);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0L = c22505Amj;
        c2SdA05.A02.set(0);
        c2SdA05.A2R(this.A00);
        c2SdA05.A2P((C4FK) c2jgA00.A00());
        InterfaceC44603KzN interfaceC44603KzN = this.A08;
        if (interfaceC44603KzN == null) {
            interfaceC44603KzN = A0H;
        }
        c2SdA05.A2Y(interfaceC44603KzN);
        c2SdA05.A2a(this.A0D);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V2.A00, 0);
        c1071951tA05.A1A(C01882._name_removed__res_0x7f190002);
        c1071951tA05.A2O();
        c1071951tA05.A0R();
        c1071951tA05.A1K(C01882._name_removed__res_0x7f190002);
        c1071951tA05.A0D();
        c2h4A0V2.A00(c1071951tA05.A01);
        c2SdA05.A2U(C2H5.A02(c41681s62, c2h4A0V2));
        Integer num = this.A0C;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C2IM c2imA05 = C2IK.A05(c2h4A0V3.A00, 0);
        c2imA05.A36(false);
        c2imA05.A0Y(0.0f);
        c2imA05.A0Z(0.0f);
        c2imA05.A2P();
        c2imA05.A2W();
        c2imA05.A2o(num != null ? num.intValue() : -1);
        c2imA05.A2r(2132022997);
        c2imA05.A2t(C01882._name_removed__res_0x7f19000a);
        c2h4A0V3.A00(c2imA05.A2N());
        c2SdA05.A2T(C2H5.A02(c41681s62, c2h4A0V3));
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A02);
        C89744Gn c89744Gn2 = this.A03;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V5);
        AbstractC165607oQ.A1M(c2ggA0K);
        c2ggA0K.A17(2132019675);
        AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A1c, c45761zkA0D);
        c2ggA0K.A1O(2132344837);
        c2ggA0K.A2P(num != null ? num.intValue() : -1);
        c2ggA0K.A1a(c89744Gn2);
        AbstractC165617oR.A17(c2ggA0K, c2h4A0V5);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0V(c41681s63, c2h4A0V5), c41681s63, c2h4A0V4);
        C2IM c2imA052 = C2IK.A05(c2h4A0P.A00, 0);
        c2imA052.A36(false);
        c2imA052.A0Y(0.0f);
        c2imA052.A0Z(0.0f);
        c2imA052.A2P();
        c2imA052.A2W();
        c2imA052.A2o(num != null ? num.intValue() : -1);
        c2imA052.A2r(2132022998);
        c2imA052.A2t(C01882._name_removed__res_0x7f190017);
        AbstractC22359AkK.A1I(c2imA052.A2N(), c41681s63, c2h4A0P, c2h4A0V4);
        c2SdA05.A2S(C2H5.A02(c41681s62, c2h4A0V4));
        if (!this.A0E) {
            interfaceC118555i8 = null;
        }
        c2sv.A0O = interfaceC118555i8;
        AbstractC49322Fi.A00(c2SdA05, this.A07);
        c2h4A0V.A00(c2SdA05.A2N());
        C24750yX.areEqual(c45441zCA013, new C45441zC(fA0o));
        return AbstractC22352AkD.A0V(C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q), c03rArrA1Q, null);
    }
}
