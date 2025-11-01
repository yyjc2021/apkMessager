package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25432BwW extends AbstractC63432tz {
    public static final EB8 A09 = C142546ld.A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A05;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EB8 A08;

    public C25432BwW() {
        super("AlbumComponent");
        this.A00 = -1;
        this.A08 = A09;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != 1443438312) {
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        GDY gdy = ((CoI) obj).A00;
        C25432BwW c25432BwW = (C25432BwW) c4aq;
        FbUserSession fbUserSession = c25432BwW.A01;
        MigColorScheme migColorScheme = c25432BwW.A07;
        int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
        C24750yX.A0F(gdy);
        C24750yX.A0G(gdy, iA04);
        C31965EwV c31965EwV = new C31965EwV();
        c31965EwV.A02 = fbUserSession;
        c31965EwV.A04 = gdy;
        c31965EwV.A03 = migColorScheme;
        c31965EwV.A00 = -1;
        c31965EwV.A01 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31965EwV;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        InterfaceC44603KzN interfaceC44603KzNACS;
        FbUserSession fbUserSession = this.A01;
        C89744Gn c89744Gn = this.A05;
        EB8 eb8 = this.A08;
        C89744Gn c89744GnA0D = this.A06;
        int i = this.A00;
        C1GB c1gbA0X = this.A02;
        C1GB c1gbA0X2 = this.A03;
        C1GB c1gbA0X3 = this.A04;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C18O.A1L(c89744Gn, 2, eb8);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A15(i);
        c2SdA05.A2a(zA0Q);
        if (c1gbA0X == null) {
            C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
            c26uA0Q.A2V();
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            c2imA05.A36(false);
            c2imA05.A0Y(0.0f);
            c2imA05.A0Z(0.0f);
            c2imA05.A2P();
            c2imA05.A2W();
            c2imA05.A2r(2132018539);
            c2imA05.A2t(C01882._name_removed__res_0x7f19000a);
            c1gbA0X = AbstractC165607oQ.A0X(c26uA0Q, c2imA05.A2N());
        }
        c2SdA05.A2S(c1gbA0X);
        if (c1gbA0X2 == null) {
            C26u c26uA0Q2 = AbstractC22353AkE.A0Q(c41681s6, 0);
            c26uA0Q2.A2V();
            C2IM c2imA052 = C2IK.A05(c41681s6, 0);
            c2imA052.A36(false);
            c2imA052.A0Y(0.0f);
            c2imA052.A0Z(0.0f);
            c2imA052.A2P();
            c2imA052.A2W();
            c2imA052.A2r(2132018538);
            c2imA052.A2t(C01882._name_removed__res_0x7f19000a);
            c1gbA0X2 = AbstractC165607oQ.A0X(c26uA0Q2, c2imA052.A2N());
        }
        c2SdA05.A2T(c1gbA0X2);
        if (c1gbA0X3 == null) {
            C26u c26uA0Q3 = AbstractC22353AkE.A0Q(c41681s6, 0);
            c26uA0Q3.A2V();
            C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
            c1071951tA05.A1A(C01882._name_removed__res_0x7f190002);
            c1071951tA05.A2O();
            c1071951tA05.A0R();
            c1071951tA05.A1K(C01882._name_removed__res_0x7f190002);
            c1071951tA05.A0D();
            c1gbA0X3 = AbstractC165607oQ.A0X(c26uA0Q3, c1071951tA05.A01);
        }
        c2SdA05.A2U(c1gbA0X3);
        c2SdA05.A1P(C01882._name_removed__res_0x7f190004);
        if (C18N.A1X(C1CO.A03(), 72340920145746073L)) {
            C59F c59f = new C59F();
            c59f.A01 = 2;
            interfaceC44603KzNACS = c59f.ACS();
        } else {
            interfaceC44603KzNACS = new C2SW().ACS();
        }
        c2SdA05.A2Y(interfaceC44603KzNACS);
        AbstractC22352AkD.A1I(c41681s6);
        C25610BzO c25610BzO = new C25610BzO();
        c25610BzO.A00 = fbUserSession;
        c25610BzO.A03 = eb8;
        c25610BzO.A01 = c89744Gn;
        if (c89744GnA0D == null) {
            c89744GnA0D = c41681s6.A0D(C25432BwW.class, "AlbumComponent", 1443438312);
        }
        c25610BzO.A02 = c89744GnA0D;
        c25610BzO.A04 = c41681s6.A0P(2132018533);
        c2SdA05.A2W(c25610BzO);
        c2SdA05.A0T();
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A05, null, this.A08, this.A02, this.A03, this.A01, this.A04, this.A07, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25432BwW c25432BwW = (C25432BwW) super.makeShallowCopy();
        c25432BwW.A02 = AbstractC22356AkH.A0L(c25432BwW.A02);
        c25432BwW.A03 = AbstractC22356AkH.A0L(c25432BwW.A03);
        C1GB c1gb = c25432BwW.A04;
        c25432BwW.A04 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25432BwW;
    }
}
