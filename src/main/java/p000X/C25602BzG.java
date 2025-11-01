package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25602BzG extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C57162hE A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public C25602BzG() {
        super("CoplayDrawerAppSection");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0145 A[PHI: r1
      0x0145: PHI (r1v27 com.facebook.graphservice.interfaces.PaginableList) = (r1v25 com.facebook.graphservice.interfaces.PaginableList), (r1v31 com.facebook.graphservice.interfaces.PaginableList) binds: [B:30:0x0120, B:28:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        BOG bog;
        String strA0t;
        BOF bofA0w;
        BOE boeA0w;
        int i;
        BOE boeA0w2;
        boolean z;
        boolean zAreEqual;
        BOF bofA0w2;
        BOE boeA0w3;
        BOF bofA0w3;
        BOE boeA0w4;
        BOE boeA0w5;
        C2Pu c2PuA0W;
        PaginableList paginableListA0E;
        HT4 ht4A0J;
        String strA0m = null;
        switch (c89744Gn.A01) {
            case -1338247159:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                C57162hE c57162hE = ((C25602BzG) c4aq).A01;
                C24750yX.A0I(c44101wk, c57162hE);
                C38746IXj.A00(c57162hE, c44101wk);
                return null;
            case -1172416699:
                C2QO c2qo = (C2QO) obj;
                C4AQ c4aq2 = c89744Gn.A00.A01;
                int i2 = c2qo.A00;
                BOG bog2 = (BOG) c2qo.A01;
                FbUserSession fbUserSession = ((C25602BzG) c4aq2).A00;
                C18P.A1J(fbUserSession, bog2);
                BOF bofA0w4 = bog2.A0w();
                if (bofA0w4 != null) {
                    C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                    BOE boeA0w6 = bofA0w4.A0w();
                    int intValue = bog2.getIntValue(-1140089659);
                    int intValue2 = bog2.getIntValue(-462657065);
                    CM9 cm9 = (CM9) bog2.A0h(CM9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1829500859);
                    Integer numValueOf = Integer.valueOf(bog2.getIntValue(173778819));
                    String strA0t2 = bog2.A0t(98240899);
                    C25074Bq3 c25074Bq3 = new C25074Bq3();
                    c25074Bq3.A04 = fbUserSession;
                    c25074Bq3.A05 = boeA0w6;
                    c25074Bq3.A00 = i2;
                    c25074Bq3.A02 = intValue;
                    c25074Bq3.A01 = intValue2;
                    c25074Bq3.A03 = cm9;
                    c25074Bq3.A06 = numValueOf;
                    c25074Bq3.A07 = strA0t2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return AbstractC22354AkF.A0d(c25074Bq3, c2q5A0X);
                }
                return null;
            case 851046848:
                C82803sj c82803sj = (C82803sj) obj;
                BOG bog3 = (BOG) c82803sj.A01;
                bog = (BOG) c82803sj.A00;
                strA0t = null;
                if (bog3 != null && (bofA0w = bog3.A0w()) != null && (boeA0w = bofA0w.A0w()) != null) {
                    i = 3355;
                    if (boeA0w.A0m() != null) {
                        BOF bofA0w5 = bog3.A0w();
                        if (bofA0w5 != null && (boeA0w2 = bofA0w5.A0w()) != null) {
                            strA0m = boeA0w2.A0m();
                        }
                        if (bog != null && (bofA0w2 = bog.A0w()) != null && (boeA0w3 = bofA0w2.A0w()) != null) {
                            strA0t = boeA0w3.A0t(i);
                        }
                        zAreEqual = C24750yX.areEqual(strA0m, strA0t);
                        z = true;
                        if (!zAreEqual) {
                        }
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                BOG bog4 = (BOG) c2qd.A01;
                bog = (BOG) c2qd.A00;
                strA0t = null;
                if (bog4 != null && (bofA0w3 = bog4.A0w()) != null && (boeA0w4 = bofA0w3.A0w()) != null) {
                    i = 3355;
                    if (boeA0w4.A0m() != null) {
                        BOF bofA0w6 = bog4.A0w();
                        if (bofA0w6 != null && (boeA0w5 = bofA0w6.A0w()) != null) {
                            strA0m = boeA0w5.A0m();
                        }
                        if (bog != null) {
                            strA0t = boeA0w3.A0t(i);
                            break;
                        }
                        zAreEqual = C24750yX.areEqual(strA0m, strA0t);
                        z = true;
                        if (!zAreEqual) {
                        }
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 1248834204:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf2.A00;
                C25602BzG c25602BzG = (C25602BzG) c4aq3;
                FbUserSession fbUserSession2 = c25602BzG.A00;
                C52082Sn c52082Sn = c25602BzG.A02;
                C24750yX.A0I(c44101wk2, fbUserSession2);
                C89744Gn c89744GnA0D = AbstractC90174Ip.A0D(c44101wk2, C25602BzG.class, "CoplayDrawerAppSection", -1338247159);
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk2);
                C24191Bbo c24191Bbo = new C24191Bbo();
                c24191Bbo.A00 = fbUserSession2;
                c24191Bbo.A02 = c52082Sn;
                c24191Bbo.A01 = c89744GnA0D;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22358AkJ.A0W(c24191Bbo, c51502PvA00);
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf3.A01;
                C44101wk c44101wk3 = (C44101wk) c1gf3.A00;
                HT4 ht4 = (HT4) jtj.A03;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                EnumC36982HgW enumC36982HgW = jtj.A00;
                Throwable th = jtj.A04;
                C25602BzG c25602BzG2 = (C25602BzG) c4aq4;
                C57162hE c57162hE2 = c25602BzG2.A01;
                FbUserSession fbUserSession3 = c25602BzG2.A00;
                C52082Sn c52082Sn2 = c25602BzG2.A02;
                boolean zA0Q = C24750yX.A0Q(0, c44101wk3, c57162hE2);
                C24750yX.A0G(fbUserSession3, 2);
                C22539AnJ c22539AnJA0c = AbstractC22358AkJ.A0c();
                C0NH c0nhA0O = C18P.A0O();
                C8IE c8ie = (C8IE) C1C7.A02(null, fbUserSession3, 67894);
                C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                if (enumC46569MFw != null) {
                    int iOrdinal = enumC46569MFw.ordinal();
                    if (iOrdinal == zA0Q) {
                        C27792D4l c27792D4lA03 = c22539AnJA0c.A03(fbUserSession3);
                        c27792D4lA03.A01 = EnumC26023CNx.A05;
                        c27792D4lA03.A00 = CO3.A0L;
                        c27792D4lA03.A01();
                        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk3);
                        C24079Ba0 c24079Ba0 = new C24079Ba0();
                        c24079Ba0.A00 = fbUserSession3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2PuA0W = AbstractC22358AkJ.A0W(c24079Ba0, c51502PvA002);
                    } else if (iOrdinal == 2) {
                        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C23531BBw.class, -1642127696, 2027601498)) == null) {
                            paginableListA0E = null;
                        } else {
                            paginableListA0E = ht4A0J.A0E("apps_paginated", BOG.class, -1550937935);
                            if (paginableListA0E != null && !paginableListA0E.list.isEmpty()) {
                                C8IE c8ie2 = (C8IE) C1C7.A02(null, fbUserSession3, 67894);
                                C38746IXj c38746IXj = new C38746IXj();
                                c38746IXj.A05 = paginableListA0E;
                                ((AbstractC874845h) c38746IXj).A02 = c57162hE2;
                                c38746IXj.A0F = enumC36982HgW;
                                c38746IXj.A0B = AbstractC90174Ip.A0E(c44101wk3, C25602BzG.class, "CoplayDrawerAppSection", -1172416699);
                                c38746IXj.A08 = AbstractC90174Ip.A0A(c44101wk3, C25602BzG.class, "CoplayDrawerAppSection");
                                c38746IXj.A07 = AbstractC90174Ip.A0B(c44101wk3, C25602BzG.class, "CoplayDrawerAppSection");
                                c38746IXj.A0A = AbstractC90174Ip.A0E(c44101wk3, C25602BzG.class, "CoplayDrawerAppSection", 1248834204);
                                c38746IXj.A0I = false;
                                C24079Ba0 c24079Ba02 = new C24079Ba0();
                                c24079Ba02.A00 = fbUserSession3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c38746IXj.A06 = c24079Ba02.makeShallowCopy();
                                c38746IXj.A0H = zA0Q;
                                c38746IXj.A0I = false;
                                c38746IXj.A0J = zA0Q;
                                c38746IXj.A00 = c8ie2.A01;
                                c38746IXj.A02 = c8ie2.A02;
                                C52052Sj c52052SjA0H = c38746IXj.A0E;
                                if (c52052SjA0H == null) {
                                    c52052SjA0H = AbstractC90174Ip.A0H(c38746IXj, c44101wk3, 388289342);
                                }
                                c38746IXj.A0E = c52052SjA0H;
                                C52052Sj c52052SjA0H2 = c38746IXj.A0C;
                                if (c52052SjA0H2 == null) {
                                    c52052SjA0H2 = AbstractC90174Ip.A0H(c38746IXj, c44101wk3, -684146657);
                                }
                                c38746IXj.A0C = c52052SjA0H2;
                                C52052Sj c52052SjA0H3 = c38746IXj.A0D;
                                if (c52052SjA0H3 == null) {
                                    c52052SjA0H3 = AbstractC90174Ip.A0H(c38746IXj, c44101wk3, -323305309);
                                }
                                c38746IXj.A0D = c52052SjA0H3;
                                c2PuA0W = c38746IXj;
                            }
                        }
                        if (c8ie.A0J) {
                            C27792D4l c27792D4lA02 = c22539AnJA0c.A02(CO6.A08, fbUserSession3);
                            c27792D4lA02.A05 = th;
                            c27792D4lA02.A01();
                            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk3);
                            C24191Bbo c24191Bbo2 = new C24191Bbo();
                            c24191Bbo2.A00 = fbUserSession3;
                            c24191Bbo2.A02 = c52082Sn2;
                            c24191Bbo2.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2PuA0W = AbstractC22358AkJ.A0W(c24191Bbo2, c51502PvA003);
                        }
                    } else if (iOrdinal == 3) {
                        c0nhA0O.DBI("CoplayDrawerAppSectionSpec", AnonymousClass001.A0Z(th, "Data fetched failed with error: ", AnonymousClass001.A0k()));
                        C27792D4l c27792D4lA022 = c22539AnJA0c.A02(CO6.A08, fbUserSession3);
                        c27792D4lA022.A05 = th;
                        c27792D4lA022.A01();
                        if (c8ie.A0J) {
                            C51502Pv c51502PvA004 = C2Pu.A00(c44101wk3);
                            C24191Bbo c24191Bbo3 = new C24191Bbo();
                            c24191Bbo3.A00 = fbUserSession3;
                            c24191Bbo3.A02 = c52082Sn2;
                            c24191Bbo3.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2PuA0W = AbstractC22358AkJ.A0W(c24191Bbo3, c51502PvA004);
                        }
                    }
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
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A03;
        C24750yX.A0I(c44101wk, fbUserSession);
        C8IE c8ie = (C8IE) C1C7.A02(null, fbUserSession, 67894);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C24885Bn0 c24885Bn0 = new C24885Bn0();
        c24885Bn0.A01 = z;
        c24885Bn0.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51502PvA00.A05(c24885Bn0);
        c51502PvA00.A03();
        c45131yYA0W.A00(c51502PvA00);
        AbstractC22352AkD.A1I(c44101wk);
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A01 = C18N.A1X(C1CO.A08(), 2342156553977863483L) ? C18N.A0B(C1CO.A08(), 36595019740940879L) * 86400 : 0L;
        c38742IXf.A00 = C1CO.A0C(2342156553977863483L) ? C18N.A0B(C1CO.A08(), 36595019740940879L) * 86400 : 0L;
        c38742IXf.A05 = new DJM(c8ie);
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C25602BzG.class, "CoplayDrawerAppSection");
        C45141yZ c45141yZ = c45131yYA0W.A00;
        c45141yZ.A00.add(c38742IXf);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
        anonymousClass273A01.A0a(100.0f);
        AbstractC22360AkL.A1F(anonymousClass273A01.A00, c45131yYA0W, c51502PvA002);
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
                C25602BzG c25602BzG = (C25602BzG) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25602BzG.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                C57162hE c57162hE = this.A01;
                C57162hE c57162hE2 = c25602BzG.A01;
                if (c57162hE != null) {
                    if (!c57162hE.equals(c57162hE2)) {
                        return false;
                    }
                } else if (c57162hE2 != null) {
                    return false;
                }
                C52082Sn c52082Sn = this.A02;
                C52082Sn c52082Sn2 = c25602BzG.A02;
                if (c52082Sn != null) {
                    if (!c52082Sn.equals(c52082Sn2)) {
                        return false;
                    }
                } else if (c52082Sn2 != null) {
                    return false;
                }
                if (this.A03 != c25602BzG.A03) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
