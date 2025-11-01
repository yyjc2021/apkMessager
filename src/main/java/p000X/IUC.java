package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes8.dex */
public final class IUC extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("QuicksilverDialogSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44459Kx1 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public IUC() {
        super("QuicksilverDialog");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1567544707:
                InterfaceC44459Kx1 interfaceC44459Kx1 = (InterfaceC44459Kx1) c89744Gn.A03[0];
                if (interfaceC44459Kx1 != null) {
                    interfaceC44459Kx1.CLL();
                    return null;
                }
                return null;
            case -1266599487:
                InterfaceC44459Kx1 interfaceC44459Kx12 = (InterfaceC44459Kx1) c89744Gn.A03[0];
                if (interfaceC44459Kx12 != null) {
                    interfaceC44459Kx12.CGx();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        C1GB c1gbA2N2;
        BYB bybA00;
        BYB bybA002;
        FbUserSession fbUserSession = this.A00;
        String str = this.A06;
        String str2 = this.A05;
        InterfaceC44459Kx1 interfaceC44459Kx1 = this.A01;
        InterfaceC78183kB interfaceC78183kB = this.A02;
        String str3 = this.A03;
        String str4 = this.A04;
        boolean zA0U = C24750yX.A0U(c41681s6, fbUserSession);
        Context contextA00 = C41681s6.A00(c41681s6);
        C27448CvH c27448CvH = (C27448CvH) C28231Dh.A01(contextA00, 115098);
        if (c27448CvH == null) {
            return null;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1L(C01882._name_removed__res_0x7f190014);
        if (interfaceC78183kB != null) {
            AnonymousClass334 anonymousClass334A05 = C2KA.A05(c41681s6);
            anonymousClass334A05.A2O(fbUserSession);
            anonymousClass334A05.A2P(interfaceC78183kB);
            anonymousClass334A05.A1A(2132344848);
            anonymousClass334A05.A1K(2132344848);
            anonymousClass334A05.A16(C01903.facecast_white_circle);
            anonymousClass334A05.A1P(2132344832);
            anonymousClass334A05.A1M(C01882._name_removed__res_0x7f19000e);
            anonymousClass273A01.A2O(anonymousClass334A05);
        }
        c26uA01.A2O(anonymousClass273A01);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c26uA01.A21(anonymousClass277, C01882._name_removed__res_0x7f190009);
        if (str != null) {
            C29T c29t = NPR.A05() ? C29T.A0C : C29T.A08;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(AbstractC22354AkF.A0U(contextA00));
            C2HE c2heA05 = C2H9.A05(c41681s6, zA0U ? 1 : 0);
            c2heA05.A2p(migColorSchemeA0o);
            c2heA05.A2v(zA0U);
            c2heA05.A2q(str);
            c2heA05.A2o(c29t);
            c2heA05.A2U();
            c2heA05.A1L(C01882._name_removed__res_0x7f190009);
            c1gbA2N = c2heA05.A2N();
        } else {
            c1gbA2N = null;
        }
        if (str3 != null) {
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(AbstractC22354AkF.A0U(contextA00));
            NPR.A05();
            C2HE c2heA052 = C2H9.A05(c41681s6, zA0U ? 1 : 0);
            c2heA052.A2p(migColorSchemeA0o2);
            c2heA052.A2v(zA0U);
            c2heA052.A2q(str3);
            c2heA052.A2c();
            c2heA052.A2V();
            c2heA052.A1L(C01882._name_removed__res_0x7f190009);
            c2heA052.A1z(anonymousClass277, C01882._name_removed__res_0x7f190014);
            c1gbA2N2 = c2heA052.A2N();
        } else {
            c1gbA2N2 = null;
        }
        if (str4 == null || str4.length() == 0) {
            bybA00 = null;
        } else {
            bybA00 = c27448CvH.A00(fbUserSession, c41681s6, str4);
            bybA00.A1a(c41681s6.A0G(IUC.class, "QuicksilverDialog", new Object[]{interfaceC44459Kx1}, -1266599487));
        }
        if (str2 != null) {
            bybA002 = c27448CvH.A00(fbUserSession, c41681s6, str2);
            bybA002.A1a(c41681s6.A0G(IUC.class, "QuicksilverDialog", new Object[]{interfaceC44459Kx1}, -1567544707));
        } else {
            bybA002 = null;
        }
        if (bybA00 != null && bybA002 != null) {
            bybA002.A0f(70.0f);
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2O(bybA00);
        anonymousClass273A012.A2O(bybA002);
        anonymousClass273A012.A2S(EnumC49622Gn.FLEX_END);
        anonymousClass273A012.A1L(2132344837);
        anonymousClass273A012.A1z(anonymousClass277, C01882._name_removed__res_0x7f190009);
        anonymousClass273A012.A1M(2132344837);
        c26uA01.A2P(c1gbA2N);
        c26uA01.A2P(c1gbA2N2);
        c26uA01.A2O(anonymousClass273A012);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A01, this.A00, this.A03, this.A04, this.A05, this.A02, null, null, this.A06};
    }
}
