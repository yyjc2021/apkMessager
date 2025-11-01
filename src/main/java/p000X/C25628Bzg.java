package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25628Bzg extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public C25628Bzg() {
        super("GamesDiscoveryDrawerAppSectionComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c0 A[PHI: r0 r2 r3 r5
      0x01c0: PHI (r0v22 X.BOJ) = (r0v18 X.BOJ), (r0v30 X.BOJ) binds: [B:88:0x01be, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x01c0: PHI (r2v8 java.lang.String) = (r2v5 java.lang.String), (r2v12 java.lang.String) binds: [B:88:0x01be, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x01c0: PHI (r3v5 boolean) = (r3v1 boolean), (r3v6 boolean) binds: [B:88:0x01be, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x01c0: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:88:0x01be, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ca  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean z;
        String strA0t;
        BOJ bojA0w;
        int i;
        String strA0m;
        BOJ bojA0w2;
        BOJ bojA0w3;
        BOJ bojA0w4;
        BOJ bojA0w5;
        C51502Pv c51502PvA00;
        C2Pu c2PuA0W;
        C24887Bn2 c24887Bn2;
        HT4 ht4A0J;
        PaginableList paginableListA0E;
        switch (c89744Gn.A01) {
            case -1172416699:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                int i2 = c2qo.A00;
                BOL bol = (BOL) c2qo.A01;
                C25628Bzg c25628Bzg = (C25628Bzg) c4aq;
                FbUserSession fbUserSession = c25628Bzg.A00;
                String str = c25628Bzg.A02;
                boolean z2 = c25628Bzg.A03;
                int iA04 = AbstractC93754aD.A04(c41681s6, bol, 0);
                C24750yX.A0G(fbUserSession, 3);
                C24750yX.A0G(str, 4);
                if (bol.A0w() == null) {
                    return null;
                }
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                BXP bxpA05 = C25461Bwz.A05(c41681s6);
                bxpA05.A01.A01 = fbUserSession;
                bxpA05.A02.set(1);
                BOK bokA0w = bol.A0w();
                BOJ bojA0w6 = bokA0w != null ? bokA0w.A0w() : null;
                C25461Bwz c25461Bwz = bxpA05.A01;
                c25461Bwz.A02 = bojA0w6;
                BitSet bitSet = bxpA05.A02;
                bitSet.set(0);
                c25461Bwz.A00 = i2;
                bitSet.set(iA04);
                c25461Bwz.A03 = str;
                bitSet.set(4);
                c25461Bwz.A04 = z2;
                bitSet.set(3);
                AbstractC88894Cm.A04(bitSet, bxpA05.A03);
                bxpA05.A0D();
                return AbstractC22354AkF.A0d(bxpA05.A01, c2q5A0X);
            case 851046848:
                C82803sj c82803sj = (C82803sj) obj;
                BOL bol2 = (BOL) c82803sj.A01;
                BOL bol3 = (BOL) c82803sj.A00;
                z = false;
                if (bol2 != null && bol3 != null && bol2.A0w() != null && bol3.A0w() != null) {
                    BOK bokA0w2 = bol2.A0w();
                    strA0t = null;
                    if (bokA0w2 != null && (bojA0w = bokA0w2.A0w()) != null) {
                        i = 3355;
                        if (bojA0w.A0m() != null) {
                            BOK bokA0w3 = bol2.A0w();
                            strA0m = (bokA0w3 == null || (bojA0w3 = bokA0w3.A0w()) == null) ? null : bojA0w3.A0m();
                            BOK bokA0w4 = bol3.A0w();
                            if (bokA0w4 != null && (bojA0w2 = bokA0w4.A0w()) != null) {
                                strA0t = bojA0w2.A0t(i);
                            }
                            if (AbstractC18140lj.A0c(strA0m, strA0t, z)) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                BOL bol4 = (BOL) c2qd.A01;
                BOL bol5 = (BOL) c2qd.A00;
                z = false;
                if (bol4 != null && bol5 != null && bol4.A0w() != null && bol5.A0w() != null) {
                    BOK bokA0w5 = bol4.A0w();
                    strA0t = null;
                    if (bokA0w5 != null && (bojA0w4 = bokA0w5.A0w()) != null) {
                        i = 3355;
                        if (bojA0w4.A0m() != null) {
                            BOK bokA0w6 = bol4.A0w();
                            strA0m = (bokA0w6 == null || (bojA0w5 = bokA0w6.A0w()) == null) ? null : bojA0w5.A0m();
                            BOK bokA0w7 = bol5.A0w();
                            if (bokA0w7 != null && (bojA0w2 = bokA0w7.A0w()) != null) {
                            }
                            if (AbstractC18140lj.A0c(strA0m, strA0t, z)) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C44101wk c44101wk = (C44101wk) c1gf2.A00;
                HT4 ht4 = (HT4) jtj.A03;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                Throwable th = jtj.A04;
                C25628Bzg c25628Bzg2 = (C25628Bzg) c4aq2;
                C25524By0 c25524By0 = (C25524By0) super.A03;
                FbUserSession fbUserSession2 = c25628Bzg2.A00;
                C52082Sn c52082Sn = c25628Bzg2.A01;
                boolean z3 = c25524By0.A00;
                boolean zA0Q = C24750yX.A0Q(0, c44101wk, fbUserSession2);
                C24750yX.A0G(c52082Sn, 2);
                C0NH c0nhA0O = C18P.A0O();
                C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                if (enumC46569MFw != null) {
                    int iOrdinal = enumC46569MFw.ordinal();
                    if (iOrdinal == zA0Q) {
                        c51502PvA00 = C2Pu.A00(c44101wk);
                        c24887Bn2 = new C24887Bn2(fbUserSession2, 2);
                    } else if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            c0nhA0O.DBI("GamesDiscoveryDrawerAppSectionComponentSpec", AnonymousClass001.A0Z(th, "Data fetched failed with error: ", AnonymousClass001.A0k()));
                            c51502PvA00 = C2Pu.A00(c44101wk);
                            C24107BaS c24107BaS = new C24107BaS();
                            c24107BaS.A00 = fbUserSession2;
                            c24107BaS.A01 = c52082Sn;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c24887Bn2 = c24107BaS;
                        }
                    } else if (ht4 != null && (ht4A0J = C18N.A0J(ht4, BCP.class, -1264809462, -129022500)) != null && (paginableListA0E = ht4A0J.A0E("apps_paginated", BOL.class, 1789544164)) != null) {
                        if (!paginableListA0E.hasNextPage) {
                            boolean z4 = paginableListA0E.isLoadingNext ? false : true;
                            if (z3 != z4 && c44101wk.A0V() != null) {
                                c44101wk.A0S(AbstractC22361AkM.A0H(0, z4), "updateState:GamesDiscoveryDrawerAppSectionComponent.setIsLoadingFinished");
                            }
                            C38746IXj c38746IXj = new C38746IXj();
                            c38746IXj.A05 = paginableListA0E;
                            c38746IXj.A0F = EnumC36982HgW.FROM_NETWORK;
                            c38746IXj.A0B = AbstractC90174Ip.A0E(c44101wk, C25628Bzg.class, "GamesDiscoveryDrawerAppSectionComponent", -1172416699);
                            c38746IXj.A08 = AbstractC90174Ip.A0A(c44101wk, C25628Bzg.class, "GamesDiscoveryDrawerAppSectionComponent");
                            c38746IXj.A07 = AbstractC90174Ip.A0B(c44101wk, C25628Bzg.class, "GamesDiscoveryDrawerAppSectionComponent");
                            c38746IXj.A0I = !C18N.A1X(C1CO.A08(), 36321868407720348L);
                            c38746IXj.A06 = new C24887Bn2(fbUserSession2, zA0Q ? 1 : 0).makeShallowCopy();
                            c38746IXj.A0H = zA0Q;
                            c38746IXj.A0J = zA0Q;
                            c38746IXj.A00 = 3;
                            c38746IXj.A02 = 6;
                            C52052Sj c52052SjA0H = c38746IXj.A0E;
                            if (c52052SjA0H == null) {
                                c52052SjA0H = AbstractC90174Ip.A0H(c38746IXj, c44101wk, 388289342);
                            }
                            c38746IXj.A0E = c52052SjA0H;
                            C52052Sj c52052SjA0H2 = c38746IXj.A0C;
                            if (c52052SjA0H2 == null) {
                                c52052SjA0H2 = AbstractC90174Ip.A0H(c38746IXj, c44101wk, -684146657);
                            }
                            c38746IXj.A0C = c52052SjA0H2;
                            C52052Sj c52052SjA0H3 = c38746IXj.A0D;
                            if (c52052SjA0H3 == null) {
                                c52052SjA0H3 = AbstractC90174Ip.A0H(c38746IXj, c44101wk, -323305309);
                            }
                            c38746IXj.A0D = c52052SjA0H3;
                            c2PuA0W = c38746IXj;
                            c45131yYA0W.A01(c2PuA0W);
                        }
                    }
                    c2PuA0W = AbstractC22358AkJ.A0W(c24887Bn2, c51502PvA00);
                    c45131yYA0W.A01(c2PuA0W);
                }
                C45141yZ c45141yZ = c45131yYA0W.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25524By0) abstractC64162vT2).A00 = ((C25524By0) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C25524By0) super.A03).A00 = false;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C26T c26t;
        C24080Ba1 c24080Ba1;
        C2H9 c2h9A0g;
        C25524By0 c25524By0 = (C25524By0) super.A03;
        FbUserSession fbUserSession = this.A00;
        String str = this.A02;
        boolean z = this.A03;
        boolean z2 = c25524By0.A00;
        C24750yX.A0G(c44101wk, 0);
        C18P.A1I(fbUserSession, str);
        Context context = c44101wk.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        if (z) {
            C272118f.A01(132785);
            C1BN.A09();
            if (C18N.A1X(C1CO.A08(), 36321868407392666L)) {
                C2HE c2heA05 = C2H9.A05(c44101wk, 0);
                AbstractC165607oQ.A1P(c44101wk, c2heA05, 2132021747);
                c2heA05.A2V();
                c2heA05.A2b();
                c2heA05.A2t(false);
                c2h9A0g = AbstractC22353AkE.A0g(migColorSchemeA0Z, c2heA05);
            } else {
                c2h9A0g = null;
            }
            c26uA01.A2P(c2h9A0g);
            c26uA01.A0x(8.0f);
            c26uA01.A10(4.0f);
            c26t = c26uA01.A00;
        } else {
            C272118f.A01(132785);
            C23028Avh c23028Avh = new C23028Avh(c44101wk, 4);
            C0DK c0dkA0H = AbstractC165637oT.A0H(context);
            C1BN.A09();
            c0dkA0H.A03(c44101wk.A0P(2132021749));
            C2HE c2heA0V = AbstractC22363AkO.A0V(c0dkA0H, c44101wk, c44101wk.A0P(2132021743), c23028Avh);
            c2heA0V.A2V();
            c2heA0V.A2b();
            c2heA0V.A2t(false);
            c2heA0V.A2p(migColorSchemeA0Z);
            AbstractC165607oQ.A1L(c26uA01, c2heA0V);
            c26uA01.A0x(8.0f);
            c26uA01.A10(4.0f);
            c26t = c26uA01.A00;
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        AbstractC22360AkL.A1F(c26t, c45131yYA0W, C2Pu.A00(c44101wk));
        AbstractC22352AkD.A1I(c44101wk);
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A01 = 0L;
        c38742IXf.A05 = new C34957GiA(str, 0);
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C25628Bzg.class, "GamesDiscoveryDrawerAppSectionComponent");
        C45141yZ c45141yZ = c45131yYA0W.A00;
        c45141yZ.A00.add(c38742IXf);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        if (z2) {
            c24080Ba1 = new C24080Ba1();
            c24080Ba1.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24080Ba1 = null;
        }
        AbstractC22360AkL.A1F(c24080Ba1, c45131yYA0W, c51502PvA00);
        AbstractC22360AkL.A1F(AbstractC474926y.A01(c44101wk, null).A00, c45131yYA0W, C2Pu.A00(c44101wk));
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25524By0();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C25524By0();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25628Bzg c25628Bzg = (C25628Bzg) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25628Bzg.A00;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A03 == c25628Bzg.A03) {
                    C52082Sn c52082Sn = this.A01;
                    C52082Sn c52082Sn2 = c25628Bzg.A01;
                    if (c52082Sn != null) {
                        if (!c52082Sn.equals(c52082Sn2)) {
                            return false;
                        }
                    } else if (c52082Sn2 != null) {
                        return false;
                    }
                    String str = this.A02;
                    String str2 = c25628Bzg.A02;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
