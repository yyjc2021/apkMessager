package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.LsN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46152LsN extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public N2P A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C46152LsN() {
        super("AccountPasswordSetupComponent");
    }

    public static final C46157LsS A05(C41681s6 c41681s6, C89744Gn c89744Gn, C47923MqY c47923MqY, int i, boolean z, boolean z2) {
        C46133Lrn c46133LrnA05 = C46157LsS.A05(c41681s6);
        c46133LrnA05.A2P(c47923MqY);
        c46133LrnA05.A01.A07 = z;
        c46133LrnA05.A2O(i);
        c46133LrnA05.A2L(c41681s6.A0P(i));
        c46133LrnA05.A01.A02 = c89744Gn;
        c46133LrnA05.A11(AbstractC22353AkE.A00());
        c46133LrnA05.A0Y(0.0f);
        if (z2) {
            c46133LrnA05.A01.A01 = c41681s6.A0E(C46152LsN.class, "AccountPasswordSetupComponent", 96515278);
        }
        C46157LsS c46157LsSA06 = C46133Lrn.A06(c46133LrnA05);
        C24750yX.A0C(c46157LsSA06);
        return c46157LsSA06;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        C41681s6 c41681s6;
        String str;
        N2P n2p;
        boolean z2;
        int iA03;
        int i;
        switch (c89744Gn.A01) {
            case -1879460902:
                N2P n2p2 = ((C46152LsN) c89744Gn.A00.A01).A01;
                C24750yX.A0G(n2p2, 1);
                n2p2.A00();
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -952092468:
                C4AQ c4aq = c89744Gn.A00.A01;
                boolean z3 = ((C27090Coh) obj).A01;
                N2P n2p3 = ((C46152LsN) c4aq).A01;
                C24750yX.A0G(n2p3, 2);
                n2p3.A05 = z3;
                break;
            case -728244833:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                c41681s6 = c1gf.A00;
                String str2 = ((C47744MnT) obj).A00;
                C46167Lsc c46167Lsc = (C46167Lsc) AbstractC165617oR.A0K(c41681s6);
                n2p = ((C46152LsN) c4aq2).A01;
                z2 = c46167Lsc.A03;
                C24750yX.A0H(str2, 1, n2p);
                int iA032 = AbstractC44810L6p.A03(str2, 1);
                int i2 = 0;
                boolean z4 = false;
                while (i2 <= iA032) {
                    int i3 = iA032;
                    if (!z4) {
                        i3 = i2;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(str2, i3);
                    if (z4) {
                        if (!zA1K) {
                            n2p.A01 = AbstractC93754aD.A0o(iA032, i2, str2);
                            if (z2 != n2p.A01()) {
                                boolean z5 = !z2;
                                if (c41681s6.A02 != null) {
                                    c41681s6.A0T(AbstractC22360AkL.A0S(Boolean.valueOf(z5)), "updateState:AccountPasswordSetupComponent.setSaveButtonEnabled");
                                    break;
                                }
                            }
                        } else {
                            iA032--;
                        }
                    } else if (zA1K) {
                        i2++;
                    } else {
                        z4 = true;
                    }
                }
                n2p.A01 = AbstractC93754aD.A0o(iA032, i2, str2);
                if (z2 != n2p.A01()) {
                }
                break;
            case -356643487:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                String str3 = ((C47744MnT) obj).A00;
                C46167Lsc c46167Lsc2 = (C46167Lsc) AbstractC165617oR.A0K(c41681s6);
                n2p = ((C46152LsN) c4aq3).A01;
                z2 = c46167Lsc2.A03;
                C24750yX.A0H(str3, 1, n2p);
                int iA033 = AbstractC44810L6p.A03(str3, 1);
                int i4 = 0;
                boolean z6 = false;
                while (i4 <= iA033) {
                    int i5 = iA033;
                    if (!z6) {
                        i5 = i4;
                    }
                    boolean zA1K2 = AbstractC93764aE.A1K(str3, i5);
                    if (z6) {
                        if (zA1K2) {
                            iA033--;
                        } else {
                            n2p.A03 = AbstractC93754aD.A0o(iA033, i4, str3);
                            if (z2 != n2p.A01()) {
                            }
                        }
                    } else if (zA1K2) {
                        i4++;
                    } else {
                        z6 = true;
                    }
                }
                n2p.A03 = AbstractC93754aD.A0o(iA033, i4, str3);
                if (z2 != n2p.A01()) {
                }
                break;
            case -309973846:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf3.A01;
                c41681s6 = c1gf3.A00;
                str = ((C47744MnT) obj).A00;
                C46167Lsc c46167Lsc3 = (C46167Lsc) AbstractC165617oR.A0K(c41681s6);
                n2p = ((C46152LsN) c4aq4).A01;
                z2 = c46167Lsc3.A03;
                C24750yX.A0H(str, 1, n2p);
                iA03 = AbstractC44810L6p.A03(str, 1);
                i = 0;
                boolean z7 = false;
                while (i <= iA03) {
                    int i6 = iA03;
                    if (!z7) {
                        i6 = i;
                    }
                    boolean zA1K3 = AbstractC93764aE.A1K(str, i6);
                    if (z7) {
                        if (zA1K3) {
                            iA03--;
                        } else {
                            n2p.A02 = AbstractC93754aD.A0o(iA03, i, str);
                            if (z2 != n2p.A01()) {
                            }
                        }
                    } else if (zA1K3) {
                        i++;
                    } else {
                        z7 = true;
                    }
                }
                n2p.A02 = AbstractC93754aD.A0o(iA03, i, str);
                if (z2 != n2p.A01()) {
                }
                break;
            case -272271848:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq5 = c1gf4.A01;
                c41681s6 = c1gf4.A00;
                str = ((C47744MnT) obj).A00;
                C46167Lsc c46167Lsc4 = (C46167Lsc) AbstractC165617oR.A0K(c41681s6);
                n2p = ((C46152LsN) c4aq5).A01;
                z2 = c46167Lsc4.A03;
                C24750yX.A0H(str, 1, n2p);
                iA03 = AbstractC44810L6p.A03(str, 1);
                i = 0;
                boolean z8 = false;
                while (i <= iA03) {
                    int i7 = iA03;
                    if (!z8) {
                        i7 = i;
                    }
                    boolean zA1K4 = AbstractC93764aE.A1K(str, i7);
                    if (z8) {
                        if (zA1K4) {
                            iA03--;
                        } else {
                            n2p.A02 = AbstractC93754aD.A0o(iA03, i, str);
                            if (z2 != n2p.A01()) {
                            }
                        }
                    } else if (zA1K4) {
                        i++;
                    } else {
                        z8 = true;
                    }
                }
                n2p.A02 = AbstractC93754aD.A0o(iA03, i, str);
                if (z2 != n2p.A01()) {
                }
                break;
            case 96515278:
                N2P n2p4 = ((C46152LsN) c89744Gn.A00.A01).A01;
                C24750yX.A0G(n2p4, 3);
                if (AbstractC44810L6p.A01(n2p4.A04 ? n2p4.A03 : n2p4.A02) == 0) {
                    z = false;
                } else {
                    n2p4.A00();
                    z = true;
                }
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C89744Gn c89744GnA0E;
        int i;
        C47923MqY c47923MqY;
        boolean z;
        C46167Lsc c46167Lsc = (C46167Lsc) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        boolean z2 = this.A09;
        C47923MqY c47923MqY2 = c46167Lsc.A00;
        C47923MqY c47923MqY3 = c46167Lsc.A01;
        C47923MqY c47923MqY4 = c46167Lsc.A02;
        boolean z3 = c46167Lsc.A03;
        boolean z4 = this.A06;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A0u(2, migColorScheme, c47923MqY2, c47923MqY3, c47923MqY4);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c26uA01.A1t(anonymousClass277, 24.0f);
        c26uA01.A10(24.0f);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        if (z4) {
            C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c.A2h(z2 ? 2132034969 : 2132021140);
            c2heA0c.A2a();
            c2heA0c.A2U();
            c2heA0c.A2Q();
            AbstractC165607oQ.A1L(c26uA012, c2heA0c);
            C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            AbstractC165617oR.A1J(c2heA0c2, EnumC45451zD.A04, anonymousClass277);
            c2heA0c2.A0r(AbstractC165607oQ.A02(EnumC45451zD.A03));
            c2heA0c2.A2h(2132030084);
            c2heA0c2.A2Z();
            c2heA0c2.A2U();
            c2heA0c2.A2Q();
            AbstractC165607oQ.A1L(c26uA012, c2heA0c2);
        }
        c26uA01.A2P(c26uA012.A00);
        if (z2) {
            z = false;
            c26uA01.A2P(A05(c41681s6, c41681s6.A0E(C46152LsN.class, "AccountPasswordSetupComponent", -728244833), c47923MqY2, 2132021231, false, false));
            c26uA01.A2P(A05(c41681s6, c41681s6.A0E(C46152LsN.class, "AccountPasswordSetupComponent", -272271848), c47923MqY3, 2132029095, false, false));
            c89744GnA0E = c41681s6.A0E(C46152LsN.class, "AccountPasswordSetupComponent", -356643487);
            i = 2132031380;
            c47923MqY = c47923MqY4;
        } else {
            c89744GnA0E = c41681s6.A0E(C46152LsN.class, "AccountPasswordSetupComponent", -309973846);
            i = 2132029095;
            c47923MqY = c47923MqY3;
            z = true;
        }
        c26uA01.A2P(A05(c41681s6, c89744GnA0E, c47923MqY, i, z, true));
        BYA byaA05 = C25382Bvi.A05(c41681s6);
        C25382Bvi c25382Bvi = byaA05.A01;
        c25382Bvi.A00 = fbUserSession;
        byaA05.A02.set(0);
        c25382Bvi.A01 = ((AbstractC88894Cm) byaA05).A02.A0C(2132030086);
        byaA05.A02.set(1);
        byaA05.A01.A02 = z3;
        AbstractC165617oR.A1J(byaA05, EnumC45451zD.A05, anonymousClass277);
        AbstractC22354AkF.A1H(byaA05, c41681s6, C46152LsN.class, "AccountPasswordSetupComponent", -1879460902);
        AbstractC88894Cm.A00(byaA05.A02, byaA05.A03);
        byaA05.A0D();
        c26uA01.A2P(byaA05.A01);
        C1GB c1gbA2N = c26uA01.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46167Lsc();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C46167Lsc c46167Lsc = (C46167Lsc) abstractC64162vT;
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A05;
        boolean z = this.A07;
        boolean z2 = this.A08;
        AbstractC93754aD.A1M(str, str2);
        C24750yX.A0G(str3, 7);
        C47923MqY c47923MqY = new C47923MqY();
        c47923MqY.A00 = str;
        c47923MqY.A01 = z;
        C47923MqY c47923MqY2 = new C47923MqY();
        c47923MqY2.A00 = str2;
        c47923MqY2.A01 = z;
        C47923MqY c47923MqY3 = new C47923MqY();
        c47923MqY3.A00 = str3;
        c47923MqY3.A01 = z;
        Boolean boolValueOf = Boolean.valueOf(z2);
        c46167Lsc.A00 = c47923MqY;
        c46167Lsc.A01 = c47923MqY2;
        c46167Lsc.A02 = c47923MqY3;
        if (boolValueOf != null) {
            c46167Lsc.A03 = boolValueOf.booleanValue();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00, Boolean.valueOf(this.A06), this.A03, this.A04, Boolean.valueOf(this.A07), this.A05, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
