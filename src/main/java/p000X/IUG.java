package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class IUG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C45761zk A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44558Kye A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public IUG() {
        super("UserActionsInterstitial");
    }

    public static final C2H9 A05(C41681s6 c41681s6, MigColorScheme migColorScheme, CharSequence charSequence, String str) {
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2q(charSequence);
        c2heA05.A2L(charSequence);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2b();
        c2heA05.A2T();
        c2heA05.A2m(EnumC49722Gy.A03);
        c2heA05.A2O(Layout.Alignment.ALIGN_NORMAL);
        AbstractC165607oQ.A1M(c2heA05);
        c2heA05.A0I();
        c2heA05.A2A(str);
        return c2heA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1978699064:
                InterfaceC44558Kye interfaceC44558Kye = ((IUG) c89744Gn.A00.A01).A02;
                C24750yX.A0G(interfaceC44558Kye, 1);
                interfaceC44558Kye.CUW();
                break;
            case -1382336668:
                InterfaceC44558Kye interfaceC44558Kye2 = ((IUG) c89744Gn.A00.A01).A02;
                C24750yX.A0G(interfaceC44558Kye2, 1);
                interfaceC44558Kye2.CP5();
                break;
            case -1192741491:
                InterfaceC44558Kye interfaceC44558Kye3 = ((IUG) c89744Gn.A00.A01).A02;
                C24750yX.A0G(interfaceC44558Kye3, 1);
                interfaceC44558Kye3.C8T();
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -388267921:
                InterfaceC44558Kye interfaceC44558Kye4 = ((IUG) c89744Gn.A00.A01).A02;
                C24750yX.A0G(interfaceC44558Kye4, 1);
                interfaceC44558Kye4.CGc();
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass271 anonymousClass271;
        C2H9 c2h9A05;
        Class<IUG> cls;
        String str;
        int i;
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A07;
        boolean z = this.A0A;
        CharSequence charSequence2 = this.A05;
        boolean z2 = this.A0D;
        CharSequence charSequence3 = this.A08;
        boolean z3 = this.A0B;
        boolean z4 = this.A0C;
        CharSequence charSequence4 = this.A04;
        CharSequence charSequence5 = this.A09;
        C45761zk c45761zk = this.A01;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(c41681s6, 0);
        AbstractC165637oT.A1P(fbUserSession, charSequence, charSequence2);
        AbstractC93744aC.A1L(charSequence3, 6, charSequence4);
        C24750yX.A0G(charSequence5, 11);
        AbstractC22360AkL.A1R(c45761zk, migColorScheme);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0T();
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c26uA01.A0y(AbstractC165607oQ.A02(enumC45451zD));
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, charSequence, false);
        c2heA0i.A2X();
        c2heA0i.A2V();
        c2heA0i.A2O(Layout.Alignment.ALIGN_NORMAL);
        AbstractC93744aC.A1D(c2heA0i, enumC45451zD);
        c2heA0i.A0x(AbstractC165607oQ.A02(EnumC45451zD.A04));
        c2heA0i.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA01, c2heA0i);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Z(0.0f);
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        C51762Ra c51762RaA05 = C2RZ.A05(c41681s6);
        c51762RaA05.A0Z(0.0f);
        c51762RaA05.A2P(migColorScheme.Aw9());
        c51762RaA05.A0p(0.0f);
        c51762RaA05.A19(1);
        c51762RaA05.A0K();
        anonymousClass273A01.A2O(c51762RaA05);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        if (!z3 && z) {
            C2H9 c2h9A052 = A05(c41681s6, migColorScheme, charSequence2, "mute_action");
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A55;
            int iBOc = migColorScheme.BOc();
            C64X c64x = new C64X(migColorScheme.AbD());
            c64x.CxJ(true);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A1t(AnonymousClass277.ALL, 8.0f);
            c49312FhA05.A1Q(c64x);
            c49312FhA05.A2M(false);
            c49312FhA05.A2S(c45761zk.A0A(enumC34131dQ, iBOc));
            C49302Fg c49302FgA2N = c49312FhA05.A2N();
            C89744Gn c89744GnA0E = c41681s6.A0E(IUG.class, "UserActionsInterstitial", -388267921);
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A2P(c2h9A052);
            AbstractC93744aC.A1D(anonymousClass273A00, enumC45451zD);
            anonymousClass273A00.A11(AbstractC165607oQ.A02(EnumC45451zD.A03));
            anonymousClass273A00.A2P(c49302FgA2N);
            anonymousClass273A00.A2S(EnumC49622Gn.SPACE_BETWEEN);
            anonymousClass273A00.A1a(c89744GnA0E);
            anonymousClass273A00.A0I();
            anonymousClass273A00.A2M(true);
            anonymousClass273A00.A2H(true);
            c26uA01.A2P(anonymousClass273A00.A00);
        }
        if (z2) {
            C2H9 c2h9A053 = A05(c41681s6, migColorScheme, charSequence3, "remove_action");
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A2J;
            int iAmk = migColorScheme.Amk();
            C64X c64x2 = new C64X(migColorScheme.AbD());
            c64x2.CxJ(true);
            C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
            c49312FhA052.A1t(AnonymousClass277.ALL, 8.0f);
            c49312FhA052.A1Q(c64x2);
            c49312FhA052.A2M(false);
            c49312FhA052.A2S(c45761zk.A0A(enumC34131dQ2, iAmk));
            C49302Fg c49302FgA2N2 = c49312FhA052.A2N();
            C89744Gn c89744GnA0E2 = c41681s6.A0E(IUG.class, "UserActionsInterstitial", -1382336668);
            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A002.A2P(c2h9A053);
            AbstractC93744aC.A1D(anonymousClass273A002, enumC45451zD);
            anonymousClass273A002.A11(AbstractC165607oQ.A02(EnumC45451zD.A03));
            anonymousClass273A002.A2P(c49302FgA2N2);
            anonymousClass273A002.A2S(EnumC49622Gn.SPACE_BETWEEN);
            anonymousClass273A002.A1a(c89744GnA0E2);
            anonymousClass273A002.A0I();
            anonymousClass273A002.A2M(true);
            anonymousClass273A002.A2H(true);
            anonymousClass271 = anonymousClass273A002.A00;
        } else {
            anonymousClass271 = null;
        }
        c26uA01.A2P(anonymousClass271);
        if (z4) {
            c2h9A05 = A05(c41681s6, migColorScheme, charSequence4, "hide_video_action");
            cls = IUG.class;
            str = "UserActionsInterstitial";
            i = -1192741491;
        } else {
            c2h9A05 = A05(c41681s6, migColorScheme, charSequence5, "show_video_action");
            cls = IUG.class;
            str = "UserActionsInterstitial";
            i = -1978699064;
        }
        C89744Gn c89744GnA0E3 = c41681s6.A0E(cls, str, i);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2P(c2h9A05);
        AbstractC93744aC.A1D(anonymousClass273A012, enumC45451zD);
        anonymousClass273A012.A11(AbstractC165607oQ.A02(EnumC45451zD.A03));
        anonymousClass273A012.A1a(c89744GnA0E3);
        anonymousClass273A012.A0I();
        anonymousClass273A012.A2M(true);
        anonymousClass273A012.A2H(true);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A2R(C28u.STRETCH);
        anonymousClass273A013.A15(migColorScheme.AeB());
        return AbstractC22352AkD.A0S(c26uA01.A00, anonymousClass273A013);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0A), this.A03, this.A00, this.A04, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A02, this.A01, this.A05, this.A06, this.A07, this.A08, Boolean.valueOf(this.A0D), this.A09};
    }
}
