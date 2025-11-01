package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ez1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32103Ez1 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJ3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22648ApA A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EDp A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC32435FKc A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAG A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C23916BQt A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36406HRg A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EE0 A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31766EsG A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36356HPh A0B;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0C;

    public C32103Ez1() {
        super("FriendsTabUpdatesSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016c  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A0A;
        C31766EsG c31766EsG = this.A09;
        InterfaceC36406HRg interfaceC36406HRg = this.A07;
        EE0 ee0 = this.A08;
        EnumC32435FKc enumC32435FKc = this.A04;
        ImmutableList immutableList = this.A0C;
        EDp eDp = this.A03;
        C22648ApA c22648ApA = this.A02;
        EJ3 ej3 = this.A01;
        InterfaceC36356HPh interfaceC36356HPh = this.A0B;
        C23916BQt c23916BQt = this.A06;
        EAG eag = this.A05;
        C24750yX.A0I(c44101wk, fbUserSession);
        AbstractC22363AkO.A1V(migColorScheme, c31766EsG, interfaceC36406HRg, ee0, enumC32435FKc);
        AbstractC22362AkN.A1U(immutableList, eDp, c22648ApA);
        C24750yX.A0G(ej3, 10);
        AbstractC22357AkI.A1Q(c23916BQt, 12, eag);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        boolean z5 = false;
        if (C18N.A1X(ECG.A0d(68619), 36321988666477030L) && !c23916BQt.A00.isEmpty()) {
            z5 = true;
        }
        if (C18N.A1X(C1CO.A08(), 36319269952568488L)) {
            z = ej3.A03.A00.isEmpty() ? false : true;
        }
        C271818c c271818cA00 = C271818c.A00(68201);
        boolean z6 = false;
        c271818cA00.get();
        if (!C31351Sk.A03(fbUserSession)) {
            c271818cA00.get();
            if (C31351Sk.A00()) {
                if (ee0 == EE0.A02) {
                    z6 = true;
                }
            }
        }
        if (AbstractC50342Jp.A01(fbUserSession)) {
            z2 = ej3.A02.A00.isEmpty() ? false : true;
        }
        if (z5 || z || z6 || z2) {
            z3 = immutableList.isEmpty();
        }
        if (z5) {
            AbstractC22352AkD.A1I(c44101wk);
            C25625Bzd c25625Bzd = new C25625Bzd();
            c25625Bzd.A00 = fbUserSession;
            c25625Bzd.A03 = migColorScheme;
            c25625Bzd.A02 = c23916BQt;
            c25625Bzd.A01 = eag;
            c45131yYA0W.A01(c25625Bzd);
        }
        if ((C18N.A1X(C1CO.A08(), 2342162279166196903L) || z5) && z2) {
            if (z && z5) {
                AbstractC22352AkD.A1I(c44101wk);
                C32101Eyz c32101Eyz = new C32101Eyz();
                c32101Eyz.A00 = fbUserSession;
                c32101Eyz.A02 = migColorScheme;
                c32101Eyz.A01 = ej3;
                c45131yYA0W.A01(c32101Eyz);
            }
            AbstractC22352AkD.A1I(c44101wk);
            C32102Ez0 c32102Ez0 = new C32102Ez0();
            c32102Ez0.A00 = fbUserSession;
            c32102Ez0.A03 = migColorScheme;
            c32102Ez0.A01 = ej3;
            c32102Ez0.A02 = eDp;
            c45131yYA0W.A01(c32102Ez0);
            if (z && !z5) {
                AbstractC22352AkD.A1I(c44101wk);
                C32101Eyz c32101Eyz2 = new C32101Eyz();
                c32101Eyz2.A00 = fbUserSession;
                c32101Eyz2.A02 = migColorScheme;
                c32101Eyz2.A01 = ej3;
                c45131yYA0W.A01(c32101Eyz2);
            }
        }
        if (z6) {
            AbstractC22352AkD.A1I(c44101wk);
            C32116EzG c32116EzG = new C32116EzG();
            c32116EzG.A00 = fbUserSession;
            c32116EzG.A03 = migColorScheme;
            c32116EzG.A02 = c31766EsG;
            c32116EzG.A01 = interfaceC36406HRg;
            c32116EzG.A04 = interfaceC36356HPh;
            c45131yYA0W.A01(c32116EzG);
        }
        if (!C1CO.A0C(2342162279166196903L) && !z5 && z2) {
            AbstractC22352AkD.A1I(c44101wk);
            C32102Ez0 c32102Ez02 = new C32102Ez0();
            c32102Ez02.A00 = fbUserSession;
            c32102Ez02.A03 = migColorScheme;
            c32102Ez02.A01 = ej3;
            c32102Ez02.A02 = eDp;
            c45131yYA0W.A01(c32102Ez02);
            if (z) {
                AbstractC22352AkD.A1I(c44101wk);
                C32101Eyz c32101Eyz3 = new C32101Eyz();
                c32101Eyz3.A00 = fbUserSession;
                c32101Eyz3.A02 = migColorScheme;
                c32101Eyz3.A01 = ej3;
                c45131yYA0W.A01(c32101Eyz3);
            }
        }
        if (z6 || z2) {
            z4 = true;
        } else {
            z4 = false;
            if (z5) {
            }
        }
        if (!z3) {
            AbstractC22352AkD.A1I(c44101wk);
            C25637Bzp c25637Bzp = new C25637Bzp();
            c25637Bzp.A00 = fbUserSession;
            c25637Bzp.A04 = migColorScheme;
            c25637Bzp.A03 = enumC32435FKc;
            c25637Bzp.A05 = immutableList;
            c25637Bzp.A02 = eDp;
            c25637Bzp.A01 = c22648ApA;
            c25637Bzp.A06 = z4;
            c45131yYA0W.A01(c25637Bzp);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32103Ez1 c32103Ez1 = (C32103Ez1) abstractC874845h;
                ImmutableList immutableList = this.A0C;
                ImmutableList immutableList2 = c32103Ez1.A0C;
                if (immutableList == null) {
                    if (immutableList2 != null) {
                        return false;
                    }
                }
                EDp eDp = this.A03;
                EDp eDp2 = c32103Ez1.A03;
                if (eDp != null) {
                    if (!eDp.equals(eDp2)) {
                        return false;
                    }
                } else if (eDp2 != null) {
                    return false;
                }
                EnumC32435FKc enumC32435FKc = this.A04;
                EnumC32435FKc enumC32435FKc2 = c32103Ez1.A04;
                if (enumC32435FKc != null) {
                    if (!enumC32435FKc.equals(enumC32435FKc2)) {
                        return false;
                    }
                } else if (enumC32435FKc2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A0A;
                MigColorScheme migColorScheme2 = c32103Ez1.A0A;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32103Ez1.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                InterfaceC36356HPh interfaceC36356HPh = this.A0B;
                InterfaceC36356HPh interfaceC36356HPh2 = c32103Ez1.A0B;
                if (interfaceC36356HPh != null) {
                    if (!interfaceC36356HPh.equals(interfaceC36356HPh2)) {
                        return false;
                    }
                } else if (interfaceC36356HPh2 != null) {
                    return false;
                }
                InterfaceC36406HRg interfaceC36406HRg = this.A07;
                InterfaceC36406HRg interfaceC36406HRg2 = c32103Ez1.A07;
                if (interfaceC36406HRg != null) {
                    if (!interfaceC36406HRg.equals(interfaceC36406HRg2)) {
                        return false;
                    }
                } else if (interfaceC36406HRg2 != null) {
                    return false;
                }
                EE0 ee0 = this.A08;
                EE0 ee02 = c32103Ez1.A08;
                if (ee0 != null) {
                    if (!ee0.equals(ee02)) {
                        return false;
                    }
                } else if (ee02 != null) {
                    return false;
                }
                C31766EsG c31766EsG = this.A09;
                C31766EsG c31766EsG2 = c32103Ez1.A09;
                if (c31766EsG != null) {
                    if (!c31766EsG.equals(c31766EsG2)) {
                        return false;
                    }
                } else if (c31766EsG2 != null) {
                    return false;
                }
                EAG eag = this.A05;
                EAG eag2 = c32103Ez1.A05;
                if (eag != null) {
                    if (!eag.equals(eag2)) {
                        return false;
                    }
                } else if (eag2 != null) {
                    return false;
                }
                C23916BQt c23916BQt = this.A06;
                C23916BQt c23916BQt2 = c32103Ez1.A06;
                if (c23916BQt != null) {
                    if (!c23916BQt.equals(c23916BQt2)) {
                        return false;
                    }
                } else if (c23916BQt2 != null) {
                    return false;
                }
                C22648ApA c22648ApA = this.A02;
                C22648ApA c22648ApA2 = c32103Ez1.A02;
                if (c22648ApA != null) {
                    if (!c22648ApA.equals(c22648ApA2)) {
                        return false;
                    }
                } else if (c22648ApA2 != null) {
                    return false;
                }
                EJ3 ej3 = this.A01;
                EJ3 ej32 = c32103Ez1.A01;
                if (ej3 != null) {
                    if (!ej3.equals(ej32)) {
                        return false;
                    }
                } else if (ej32 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
