package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ez4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32106Ez4 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ENZ A02;

    public C32106Ez4() {
        super("UserInboxOrderHistoryListSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x019a  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        HT4 ht4;
        Object obj2;
        String strName;
        String strA0n;
        HT4 ht4A0O;
        C45131yY c45131yYA0W;
        HT4 ht42;
        PaginableList paginableListA0E;
        switch (c89744Gn.A01) {
            case -680621655:
                C82803sj c82803sj = (C82803sj) obj;
                ht4 = (HT4) c82803sj.A01;
                obj2 = c82803sj.A00;
                break;
            case 239257522:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                HT4 ht43 = (HT4) ((C2QO) obj).A01;
                C32106Ez4 c32106Ez4 = (C32106Ez4) c4aq;
                FbUserSession fbUserSession = c32106Ez4.A00;
                MigColorScheme migColorScheme = c32106Ez4.A01;
                C24750yX.A0G(c44101wk, 0);
                C18Q.A0W(fbUserSession, migColorScheme, ht43);
                HT4 ht4A0K = AbstractC165647oU.A0K(ht43, C30807EcK.class, -1391701766, 1168480582);
                HT4 ht4A0P = ECF.A0P(ht4A0K, C30805EcI.class, 293223402);
                BusinessInboxPlacedOrder businessInboxPlacedOrder = null;
                String strA0l = ht4A0P != null ? ht4A0P.A0l() : null;
                HT4 ht4A0J = C18N.A0J(ht4A0K, C30806EcJ.class, 185007539, -1278283339);
                String strA0t = ht4A0J != null ? ht4A0J.A0t(1814466875) : null;
                String strA0m = ht4A0K.A0m();
                String strA0t2 = ht4A0K.A0t(640036448);
                String strA0t3 = ht4A0K.A0t(-391240450);
                FME fme = (FME) ht4A0K.A0h(FME.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 222999587);
                if (fme == null || (strName = fme.name()) == null) {
                    strName = "ORDER_DETAILS";
                }
                C24750yX.A0C(ht4A0K.A0c(845854766, C30803EcG.class, 1856191250));
                if (!AbstractC165607oQ.A0x(ht4A0K, C30803EcG.class, 845854766, 1856191250).isEmpty()) {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0K, C30803EcG.class, 845854766, 1856191250), 0), C30802EcF.class, -275245112, -644005962);
                    if (immutableListA0x.isEmpty() || (strA0n = AbstractC165607oQ.A0G(immutableListA0x, 0).A0n()) == null) {
                        HT4 ht4A0P2 = ECF.A0P(ht4A0K, C30805EcI.class, 293223402);
                        strA0n = (ht4A0P2 == null || (ht4A0O = ECF.A0O(ht4A0P2, C30804EcH.class, 422843855)) == null) ? null : ht4A0O.A0n();
                    }
                }
                if (strA0l != null && strA0m != null && strA0t2 != null) {
                    long jA07 = ECF.A07(ht4A0K, 1932333101);
                    businessInboxPlacedOrder = new BusinessInboxPlacedOrder();
                    businessInboxPlacedOrder.A01 = strA0l;
                    businessInboxPlacedOrder.A02 = strA0t;
                    businessInboxPlacedOrder.A03 = strA0m;
                    businessInboxPlacedOrder.A04 = strName;
                    businessInboxPlacedOrder.A05 = strA0t3;
                    businessInboxPlacedOrder.A06 = strA0t2;
                    businessInboxPlacedOrder.A00 = jA07;
                    businessInboxPlacedOrder.A07 = strA0n;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                AbstractC272018e.A05(99594);
                return C34426GQx.A01(fbUserSession, c44101wk, businessInboxPlacedOrder, migColorScheme, FiA.class, "user_inbox");
            case 1171108835:
                C2QD c2qd = (C2QD) obj;
                ht4 = (HT4) c2qd.A01;
                obj2 = c2qd.A00;
                break;
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf2.A00;
                HT4 ht44 = (HT4) jtj.A03;
                EnumC36982HgW enumC36982HgW = jtj.A00;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                C32106Ez4 c32106Ez42 = (C32106Ez4) c4aq2;
                FbUserSession fbUserSession2 = c32106Ez42.A00;
                MigColorScheme migColorScheme2 = c32106Ez42.A01;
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
                    if (ht44 != null && (ht42 = (HT4) ht44.A0V(C30800EcD.class, -218184853)) != null && (paginableListA0E = ht42.A0E("buyer_hub_orders_paginating", C30799EcC.class, -133633705)) != null) {
                        C38746IXj c38746IXj = new C38746IXj();
                        c38746IXj.A05 = paginableListA0E;
                        c38746IXj.A0B = AbstractC90174Ip.A0C(c44101wk2, C32106Ez4.class, "UserInboxOrderHistoryListSection");
                        c38746IXj.A06 = AbstractC165627oS.A0U(C34426GQx.A00(c44101wk2, migColorScheme2));
                        c38746IXj.A0F = enumC36982HgW;
                        c38746IXj.A08 = AbstractC90174Ip.A08(c44101wk2, C32106Ez4.class, "UserInboxOrderHistoryListSection");
                        c38746IXj.A07 = AbstractC90174Ip.A09(c44101wk2, C32106Ez4.class, "UserInboxOrderHistoryListSection");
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
        HT4 ht45 = (HT4) obj2;
        C18P.A1I(ht4, ht45);
        return Boolean.valueOf(C24750yX.areEqual(AbstractC165647oU.A0K(ht4, C30807EcK.class, -1391701766, 1168480582).A0m(), AbstractC165647oU.A0K(ht45, C30807EcK.class, -1391701766, 1168480582).A0m()));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ENZ enz = this.A02;
        C24750yX.A0I(c44101wk, enz);
        C45141yZ c45141yZ = new C45141yZ();
        C38738IXb c38738IXb = new C38738IXb();
        c38738IXb.A04 = enz;
        c38738IXb.A01 = AbstractC90174Ip.A06(c44101wk, C32106Ez4.class, "UserInboxOrderHistoryListSection");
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
                C32106Ez4 c32106Ez4 = (C32106Ez4) abstractC874845h;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c32106Ez4.A01;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32106Ez4.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ENZ enz = this.A02;
                ENZ enz2 = c32106Ez4.A02;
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
