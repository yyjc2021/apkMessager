package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25624Bzc extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6C A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25624Bzc() {
        super("MSGRSupportInboxListSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027c  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C1GB c1gbA0P;
        boolean z;
        String str;
        BOU bouA0w;
        PaginableList paginableListA0E;
        int i = c89744Gn.A01;
        if (i == -657198752) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            BOT bot = (BOT) ((C2QO) obj).A01;
            C25624Bzc c25624Bzc = (C25624Bzc) c4aq;
            FbUserSession fbUserSession = c25624Bzc.A00;
            MigColorScheme migColorScheme = c25624Bzc.A02;
            C6C c6c = c25624Bzc.A01;
            C23614BFb c23614BFbA0w = bot.A0w();
            C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
            if (c23614BFbA0w == null) {
                c1gbA0P = AbstractC22352AkD.A0P();
            } else {
                Bu6 bu6 = new Bu6();
                BXY bxy = new BXY(bu6, c41681s6, 0, 0);
                bxy.A03 = new String[]{"clickListener", "colorScheme", "fbUserSession", "item"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                bxy.A02 = bitSetA1D;
                bxy.A01 = bu6;
                bxy.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bu6.A00 = fbUserSession;
                bitSetA1D.set(2);
                bu6.A02 = c6c;
                bitSetA1D.set(0);
                C23614BFb c23614BFbA0w2 = bot.A0w();
                Bu6 bu62 = bxy.A01;
                bu62.A01 = c23614BFbA0w2;
                BitSet bitSet = bxy.A02;
                bitSet.set(3);
                bu62.A03 = migColorScheme;
                bitSet.set(1);
                AbstractC88894Cm.A05(bitSet, bxy.A03, 4);
                bxy.A0D();
                c1gbA0P = bxy.A01;
            }
            return AbstractC22354AkF.A0d(c1gbA0P, c2q5A0X);
        }
        if (i == 947264300) {
            C2QD c2qd = (C2QD) obj;
            BOT bot2 = (BOT) c2qd.A01;
            BOT bot3 = (BOT) c2qd.A00;
            if (bot2 == null || bot3 == null || bot2.A0w() == null || bot3.A0w() == null || bot2.A0w().A0t(228497566) == null || bot3.A0w().A0t(228497566) == null) {
                z = false;
            } else {
                z = true;
                if (!AbstractC54002ao.A01(bot2.A0w().A0t(228497566), bot3.A0w().A0t(228497566))) {
                }
            }
            return Boolean.valueOf(z);
        }
        if (i != 1935729872) {
            return null;
        }
        JTJ jtj = (JTJ) obj;
        C1GF c1gf2 = c89744Gn.A00;
        C4AQ c4aq2 = c1gf2.A01;
        C44101wk c44101wk = (C44101wk) c1gf2.A00;
        EnumC46569MFw enumC46569MFw = jtj.A01;
        EnumC36982HgW enumC36982HgW = jtj.A00;
        Throwable th = jtj.A04;
        BOV bov = (BOV) jtj.A03;
        C25624Bzc c25624Bzc2 = (C25624Bzc) c4aq2;
        C25528By4 c25528By4 = (C25528By4) this.A03;
        FbUserSession fbUserSession2 = c25624Bzc2.A00;
        MigColorScheme migColorScheme2 = c25624Bzc2.A02;
        boolean z2 = c25528By4.A00;
        C27570Cxo c27570Cxo = (C27570Cxo) AbstractC272018e.A05(82758);
        GE3 ge3 = (GE3) C272118f.A01(99686);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        int iOrdinal = enumC46569MFw.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            BZP bzpA05 = C25452Bwq.A05(c44101wk);
            bzpA05.A2Q(fbUserSession2);
            bzpA05.A01.A04 = EnumC49622Gn.CENTER;
            bzpA05.A0G();
            bzpA05.A2R(migColorScheme2);
            c51502PvA00.A05(bzpA05.A2N());
            AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
            if (enumC46569MFw != EnumC46569MFw.INITIAL_STATE) {
                ge3.A03("load_more_started");
            }
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                C24750yX.A0G(fbUserSession2, 0);
                String message = th != null ? th.getMessage() : null;
                if (message == null) {
                    message = "Unknown Error";
                }
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27570Cxo.A00), "msgr_sinbox_item_list_render_failed");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("exception_message", message);
                    c62112rgA0A.A6X(AbstractC44809L6o.A00(7), 1L);
                    c62112rgA0A.Beo();
                }
                ge3.A04("load_more_failed", th != null ? th.getMessage() : null);
            }
        } else if (bov.A0w() == null || (bouA0w = bov.A0w()) == null || (paginableListA0E = bouA0w.A0w().A0E("sinbox_items_list_connection_paginating", BOT.class, -1495019863)) == null || !(paginableListA0E.hasNextPage || paginableListA0E.hasPreviousPage || !paginableListA0E.list.isEmpty())) {
            if (bov.A0w() != null && bov.A0w().A0w().A0t(1977850275) != null) {
                C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                C25297Bty c25297Bty = new C25297Bty();
                BXX bxx = new BXX(c25297Bty, c44101wk, 0, 0);
                bxx.A03 = new String[]{"colorScheme", "fbUserSession", "message"};
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
                bxx.A02 = bitSetA1D2;
                bxx.A01 = c25297Bty;
                bxx.A00 = c44101wk;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25297Bty.A00 = fbUserSession2;
                bitSetA1D2.set(1);
                String strA0t = bov.A0w().A0w().A0t(1977850275);
                C25297Bty c25297Bty2 = bxx.A01;
                c25297Bty2.A02 = strA0t;
                BitSet bitSet2 = bxx.A02;
                bitSet2.set(2);
                c25297Bty2.A01 = migColorScheme2;
                bitSet2.set(0);
                AbstractC88894Cm.A05(bitSet2, bxx.A03, 3);
                bxx.A0D();
                c51502PvA002.A05(bxx.A01);
                AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA002);
            }
            if (!z2) {
                str = "null_state_loaded";
                ge3.A03(str);
                if (c44101wk.A0V() != null) {
                    c44101wk.A0S(AbstractC22352AkD.A0U(new Object[0], 0), "updateState:MSGRSupportInboxListSection.setLoggingDone");
                }
            }
        } else {
            if (bov.A0w() != null && bov.A0w().A0w().A0E("sinbox_items_list_connection_paginating", BOT.class, -1495019863) != null) {
                C38746IXj c38746IXj = new C38746IXj();
                c38746IXj.A05 = bov.A0w().A0w().A0E("sinbox_items_list_connection_paginating", BOT.class, -1495019863);
                c38746IXj.A0H = true;
                c38746IXj.A0F = enumC36982HgW;
                c38746IXj.A0B = AbstractC90174Ip.A0E(c44101wk, C25624Bzc.class, "MSGRSupportInboxListSection", -657198752);
                c38746IXj.A01 = 3;
                BZP bzpA052 = C25452Bwq.A05(c44101wk);
                bzpA052.A2Q(fbUserSession2);
                bzpA052.A01.A04 = EnumC49622Gn.CENTER;
                bzpA052.A0G();
                bzpA052.A2R(migColorScheme2);
                c38746IXj.A06 = AbstractC165627oS.A0U(bzpA052.A2N());
                c38746IXj.A08 = AbstractC90174Ip.A0A(c44101wk, C25624Bzc.class, "MSGRSupportInboxListSection");
                c38746IXj.A02 = 10;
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
                c45131yYA0W.A01(c38746IXj);
            }
            if (!z2) {
                C62112rg.A0A(C273418w.A03(c27570Cxo.A00), C18M.A00(1879));
                str = "load_more_succeeded";
                ge3.A03(str);
                if (c44101wk.A0V() != null) {
                }
            }
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25528By4) abstractC64162vT2).A00 = ((C25528By4) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        C45141yZ c45141yZ = new C45141yZ();
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A05 = new DJL();
        c38742IXf.A01 = 10L;
        c38742IXf.A00 = 10L;
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C25624Bzc.class, "MSGRSupportInboxListSection");
        c45141yZ.A00.add(c38742IXf);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25528By4();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C25528By4();
        }
        return abstractC874845hA0k;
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
                C25624Bzc c25624Bzc = (C25624Bzc) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25624Bzc.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25624Bzc.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C6C c6c = this.A01;
                C6C c6c2 = c25624Bzc.A01;
                if (c6c != null) {
                    if (!c6c.equals(c6c2)) {
                        return false;
                    }
                } else if (c6c2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
