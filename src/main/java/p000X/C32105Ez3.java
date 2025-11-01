package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ez3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32105Ez3 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ENZ A02;

    public C32105Ez3() {
        super("ThreadOrderHistoryListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C31636Epz c31636Epz;
        Object obj2;
        C45131yY c45131yYA0W;
        HT4 ht4;
        PaginableList paginableListA0E;
        switch (c89744Gn.A01) {
            case -680621655:
                C82803sj c82803sj = (C82803sj) obj;
                c31636Epz = (C31636Epz) c82803sj.A01;
                obj2 = c82803sj.A00;
                break;
            case 239257522:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                C31636Epz c31636Epz2 = (C31636Epz) ((C2QO) obj).A01;
                C32105Ez3 c32105Ez3 = (C32105Ez3) c4aq;
                FbUserSession fbUserSession = c32105Ez3.A00;
                MigColorScheme migColorScheme = c32105Ez3.A01;
                C24750yX.A0G(c44101wk, 0);
                C18Q.A0W(fbUserSession, migColorScheme, c31636Epz2);
                C30798EcB c30798EcBA0w = c31636Epz2.A0w();
                AbstractC272018e.A05(99594);
                return C34426GQx.A01(fbUserSession, c44101wk, C34426GQx.A02(c30798EcBA0w), migColorScheme, Fi9.class, "thread");
            case 1171108835:
                C2QD c2qd = (C2QD) obj;
                c31636Epz = (C31636Epz) c2qd.A01;
                obj2 = c2qd.A00;
                break;
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf2.A00;
                HT4 ht42 = (HT4) jtj.A03;
                EnumC36982HgW enumC36982HgW = jtj.A00;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                C32105Ez3 c32105Ez32 = (C32105Ez3) c4aq2;
                FbUserSession fbUserSession2 = c32105Ez32.A00;
                MigColorScheme migColorScheme2 = c32105Ez32.A01;
                boolean zA0Q = C24750yX.A0Q(0, c44101wk2, fbUserSession2);
                C24750yX.A0G(migColorScheme2, 2);
                C18O.A1N(enumC36982HgW, 4, enumC46569MFw);
                AbstractC272018e.A05(99594);
                int iOrdinal = enumC46569MFw.ordinal();
                if (iOrdinal == 0 || iOrdinal == zA0Q) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                    C51502Pv c51502PvA00 = C2Pu.A00(c44101wk2);
                    c51502PvA00.A05(C34426GQx.A00(c44101wk2, migColorScheme2));
                    c45131yYA0W.A00(c51502PvA00);
                } else if (iOrdinal == 2) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                    if (ht42 != null && (ht4 = (HT4) ht42.A0V(C30793Ec4.class, -445326435)) != null && (paginableListA0E = ht4.A0E("buyer_hub_orders_paginating", C31636Epz.class, 1736438095)) != null) {
                        C38746IXj c38746IXj = new C38746IXj();
                        c38746IXj.A05 = paginableListA0E;
                        c38746IXj.A0B = AbstractC90174Ip.A0C(c44101wk2, C32105Ez3.class, "ThreadOrderHistoryListSection");
                        c38746IXj.A06 = AbstractC165627oS.A0U(C34426GQx.A00(c44101wk2, migColorScheme2));
                        c38746IXj.A0F = enumC36982HgW;
                        c38746IXj.A08 = AbstractC90174Ip.A08(c44101wk2, C32105Ez3.class, "ThreadOrderHistoryListSection");
                        c38746IXj.A07 = AbstractC90174Ip.A09(c44101wk2, C32105Ez3.class, "ThreadOrderHistoryListSection");
                        C52052Sj c52052SjA0H = c38746IXj.A0E;
                        if (c52052SjA0H == null) {
                            c52052SjA0H = AbstractC90174Ip.A0H(c38746IXj, c44101wk2, 388289342);
                        }
                        c38746IXj.A0E = c52052SjA0H;
                        C52052Sj c52052SjA0H2 = c38746IXj.A0C;
                        if (c52052SjA0H2 == null) {
                            c52052SjA0H2 = AbstractC90174Ip.A0H(c38746IXj, c44101wk2, -684146657);
                        }
                        c38746IXj.A0C = c52052SjA0H2;
                        C52052Sj c52052SjA0H3 = c38746IXj.A0D;
                        if (c52052SjA0H3 == null) {
                            c52052SjA0H3 = AbstractC90174Ip.A0H(c38746IXj, c44101wk2, -323305309);
                        }
                        c38746IXj.A0D = c52052SjA0H3;
                        c45131yYA0W.A01(c38746IXj);
                    }
                } else {
                    if (iOrdinal != 3) {
                        throw C18N.A16();
                    }
                    c45131yYA0W = AbstractC22352AkD.A0W();
                }
                C45141yZ c45141yZ = c45131yYA0W.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            default:
                return null;
        }
        C31636Epz c31636Epz3 = (C31636Epz) obj2;
        C18P.A1I(c31636Epz, c31636Epz3);
        return Boolean.valueOf(C24750yX.areEqual(c31636Epz.A0w().A0m(), c31636Epz3.A0w().A0m()));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ENZ enz = this.A02;
        AbstractC93754aD.A1K(c44101wk, enz);
        C45141yZ c45141yZ = new C45141yZ();
        C38738IXb c38738IXb = new C38738IXb();
        c38738IXb.A04 = enz;
        c38738IXb.A01 = AbstractC90174Ip.A06(c44101wk, C32105Ez3.class, "ThreadOrderHistoryListSection");
        c45141yZ.A00.add(c38738IXb);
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
                C32105Ez3 c32105Ez3 = (C32105Ez3) abstractC874845h;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c32105Ez3.A01;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32105Ez3.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ENZ enz = this.A02;
                ENZ enz2 = c32105Ez3.A02;
                if (enz != null) {
                    if (!enz.equals(enz2)) {
                        return false;
                    }
                } else if (enz2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
