package com.facebook.messaging.aibot.botpicker.ugcbot.services;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BEU;
import p000X.BEV;
import p000X.BEW;
import p000X.BEX;
import p000X.BEY;
import p000X.BEZ;
import p000X.BF7;
import p000X.BF8;
import p000X.BF9;
import p000X.BFA;
import p000X.BFB;
import p000X.BOQ;
import p000X.BOR;
import p000X.BOS;
import p000X.BRS;
import p000X.BTC;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C22460Am0;
import p000X.C22613AoX;
import p000X.C23602BEp;
import p000X.C23603BEq;
import p000X.C23604BEr;
import p000X.C23605BEs;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27830D8m;
import p000X.C29009Dkz;
import p000X.C34781ei;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.DAQ;
import p000X.EnumC25989CMj;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class UgcAiBotPickerFetchSectionService {
    public BF9 A00;
    public final C273418w A01 = AbstractC22354AkF.A0G();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00f3  */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22613AoX c22613AoXA00;
        UgcAiBotPickerFetchSectionService ugcAiBotPickerFetchSectionService;
        Object objA0u;
        ?? A0y;
        HT4 ht4;
        HT4 ht4A0J;
        BOS bos;
        HT4 ht42;
        HT4 ht4A0J2;
        FbUserSession fbUserSession2 = fbUserSession;
        if (C22613AoX.A03(26, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 26);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            long jA0B = z ? C18N.A0B(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(this.A01), fbUserSession2), 72621686454354733L) : 0L;
            BF9 bf9 = this.A00;
            if (bf9 == null || AbstractC22353AkE.A1Y(bf9)) {
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str, 0);
                graphQlQueryParamSetA0U.A06(AbstractC93724aA.A00(456), str);
                graphQlQueryParamSetA0U.A05("first_page_size", 10);
                BF9 bf92 = this.A00;
                graphQlQueryParamSetA0U.A06("after", bf92 != null ? bf92.A0t(-77796550) : null);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BFB.class, null, "UGCAgentsListQuery", null, "fbandroid", null, -282766770, 0, 3786397151L, 3786397151L, false, true));
                c84793wtA0F.A0C(jA0B);
                c84793wtA0F.A0B(jA0B);
                try {
                    SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
                    C22613AoX.A01(this, fbUserSession2, c22613AoXA00, 1);
                    objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    ugcAiBotPickerFetchSectionService = this;
                } catch (Throwable th) {
                    th = th;
                    ugcAiBotPickerFetchSectionService = this;
                    objA0u = AbstractC22352AkD.A0u(th);
                    if (C0AW.A00(objA0u) != null) {
                    }
                }
            }
            return new BTC((List) C17700kr.A00, false, false);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        fbUserSession2 = (FbUserSession) c22613AoXA00.A02;
        ugcAiBotPickerFetchSectionService = (UgcAiBotPickerFetchSectionService) c22613AoXA00.A01;
        try {
            C0AX.A01(objA00);
        } catch (Throwable th2) {
            th = th2;
            objA0u = AbstractC22352AkD.A0u(th);
            if (C0AW.A00(objA0u) != null) {
            }
        }
        objA0u = (GraphQLResult) objA00;
        if (C0AW.A00(objA0u) != null) {
            DAQ.A05.A03(C0RG.A01);
            return new BTC((List) C17700kr.A00, false, false);
        }
        boolean z2 = objA0u instanceof C0AK;
        Object obj = objA0u;
        if (z2) {
            obj = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        ugcAiBotPickerFetchSectionService.A00 = (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (ht4A0J2 = C18N.A0J(ht42, BFA.class, -1031102882, -642636681)) == null) ? null : (BF9) ht4A0J2.A0S(BF9.class, -846400692);
        DAQ.A05.A03(C0RG.A00);
        if (z2) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) objA0u;
        if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J = C18N.A0J(ht4, BFA.class, -1031102882, -642636681)) == null) {
            A0y = C17700kr.A00;
        } else {
            ImmutableList immutableListA0b = ht4A0J.A0b(-1814074278, BF8.class);
            A0y = AbstractC22356AkH.A0y(immutableListA0b);
            Iterator it = immutableListA0b.iterator();
            while (it.hasNext()) {
                HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), BF7.class, -1020369585);
                BRS brsA01 = (ht4A0N == null || (bos = (BOS) AbstractC165607oQ.A0H(ht4A0N, BOS.class, -344296002, -916414434)) == null) ? null : C27830D8m.A01.A01(null, fbUserSession2, bos, null);
                if (brsA01 != null) {
                    A0y.add(brsA01);
                }
            }
        }
        BF9 bf93 = ugcAiBotPickerFetchSectionService.A00;
        return new BTC((List) A0y, false, bf93 != null && AbstractC22353AkE.A1Y(bf93));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x002a  */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.BRS] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        UgcAiBotPickerFetchSectionService ugcAiBotPickerFetchSectionService;
        Object objA0u;
        ?? A0y;
        HT4 ht4;
        HT4 ht4A0J;
        EnumC25989CMj brs;
        String strA0l;
        BEV bevA0w;
        String strA0t;
        String strA0t2;
        if (C22460Am0.A02(45, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 45);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BEZ.class, null, "MSGAiStudioYourAisQuery", null, "fbandroid", null, 1988436453, 0, 3274690154L, 3274690154L, false, true));
            c84793wtA0F.A04 = 0L;
            try {
                objA00 = C22460Am0.A00(fbUserSession, c84793wtA0F, this, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                ugcAiBotPickerFetchSectionService = this;
            } catch (Throwable th) {
                th = th;
                ugcAiBotPickerFetchSectionService = this;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) != null) {
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ugcAiBotPickerFetchSectionService = (UgcAiBotPickerFetchSectionService) c22460Am0.A01;
            try {
                C0AX.A01(objA00);
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) != null) {
                }
            }
        }
        objA0u = (GraphQLResult) objA00;
        if (C0AW.A00(objA0u) != null) {
            DAQ.A05.A03(C0RG.A01);
            return new BTC((List) C17700kr.A00, false, false);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BEY.class, -1285826590, -615750638)) == null) {
            A0y = C17700kr.A00;
        } else {
            ImmutableList immutableListA0b = ht4A0J.A0b(387061403, BEX.class);
            A0y = AbstractC22356AkH.A0y(immutableListA0b);
            Iterator it = immutableListA0b.iterator();
            while (it.hasNext()) {
                BOQ boq = (BOQ) AbstractC93734aB.A0V(it).A0T(BOQ.class, 2005791013);
                if (boq == null) {
                    brs = null;
                } else {
                    BEV bevA0w2 = boq.A0w();
                    if (bevA0w2 != null && (strA0l = bevA0w2.A0l()) != null && (bevA0w = boq.A0w()) != null && (strA0t = bevA0w.A0t(-174080651)) != null) {
                        BEV bevA0w3 = boq.A0w();
                        String strA0l2 = bevA0w3 != null ? AbstractC22363AkO.A0l(bevA0w3) : null;
                        HT4 ht4A0J2 = C18N.A0J(boq, BEU.class, -28707597, 620074637);
                        if (ht4A0J2 != null && (strA0t2 = ht4A0J2.A0t(-1383249261)) != null) {
                            String strA0m = boq.A0m();
                            HT4 ht4A0J3 = C18N.A0J(boq, BEW.class, 1192033423, 1013631373);
                            String strA0t3 = ht4A0J3 != null ? ht4A0J3.A0t(248332651) : null;
                            BEV bevA0w4 = boq.A0w();
                            brs = new BRS(C0C4.A04(strA0t), bevA0w4 != null ? (EnumC25989CMj) AbstractC22363AkO.A0g(bevA0w4) : null, 0, strA0m, strA0l, null, strA0l2, null, null, null, strA0t3, null, 0, Long.parseLong(strA0t2), false);
                        }
                    }
                }
                if (brs != null) {
                    A0y.add(brs);
                }
            }
        }
        BF9 bf9 = ugcAiBotPickerFetchSectionService.A00;
        return new BTC((List) A0y, false, bf9 != null && AbstractC22353AkE.A1Y(bf9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0026  */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        ?? A0y;
        HT4 ht4;
        HT4 ht4A0J;
        BOR bor;
        if (C29009Dkz.A03(38, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 38);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                long jA0B = z ? C18N.A0B(C34781ei.A03(AbstractC22357AkI.A0P(this.A01), fbUserSession), 72621686454354733L) : 0L;
                C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23605BEs.class, null, "UGCAgentsContinueChattingListQuery", null, "fbandroid", null, 2052884888, 0, 2607392946L, 2607392946L, false, true));
                c84793wtA0F.A0C(jA0B);
                objA00 = C29009Dkz.A00(fbUserSession, c84793wtA0F, c29009DkzA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) != null) {
            DAQ.A05.A03(C0RG.A01);
            return new BTC((List) C17700kr.A00, false, false);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C23604BEr.class, 438559218, 2004865431)) == null) {
            A0y = C17700kr.A00;
        } else {
            ImmutableList immutableListA0b = ht4A0J.A0b(1727204264, C23603BEq.class);
            A0y = AbstractC22356AkH.A0y(immutableListA0b);
            Iterator it = immutableListA0b.iterator();
            while (it.hasNext()) {
                HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C23602BEp.class, 1016408815);
                BRS brsA00 = (ht4A0N == null || (bor = (BOR) AbstractC165607oQ.A0H(ht4A0N, BOR.class, -240415760, -1137025122)) == null) ? null : C27830D8m.A00(bor, null);
                if (brsA00 != null) {
                    A0y.add(brsA00);
                }
            }
        }
        return new BTC((List) A0y, false, false);
    }
}
