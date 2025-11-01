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
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BOS;
import p000X.BRS;
import p000X.BRZ;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C22613AoX;
import p000X.C23569BDi;
import p000X.C23570BDj;
import p000X.C23571BDk;
import p000X.C23572BDl;
import p000X.C23573BDm;
import p000X.C23574BDn;
import p000X.C23575BDo;
import p000X.C23576BDp;
import p000X.C23577BDq;
import p000X.C23578BDr;
import p000X.C23954BSr;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27830D8m;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.DAQ;
import p000X.EnumC25988CMi;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class UgcAiBotSearchService {
    public final C273418w A00 = AbstractC22354AkF.A0G();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0033  */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        Object objA0u;
        List listA0y;
        HT4 ht4;
        HT4 ht4A0J;
        BOS bos;
        FbUserSession fbUserSession2 = fbUserSession;
        String str2 = str;
        if (C22613AoX.A03(29, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 29);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str2, 0);
                graphQlQueryParamSetA0U.A06("search_query", str2);
                C0M4 c0m4 = this.A00.A00;
                graphQlQueryParamSetA0U.A05("first_page_size", AbstractC22359AkK.A0v(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), fbUserSession2), 72621686454158123L));
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23578BDr.class, null, "MSGAIHomeSearchQuery", null, "fbandroid", null, -97547507, 0, 2832297103L, 2832297103L, false, true));
                c84793wtA0F.A0C(C18N.A0B(AbstractC22361AkM.A0Z(c0m4), 72621686455141167L));
                c84793wtA0F.A0B(C18N.A0B(AbstractC22361AkM.A0Z(c0m4), 72621686455141167L));
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
                C22613AoX.A01(fbUserSession2, str2, c22613AoXA00, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                str2 = (String) c22613AoXA00.A02;
                fbUserSession2 = (FbUserSession) c22613AoXA00.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        DAQ daq = DAQ.A05;
        if (thA00 != null) {
            daq.A05(C0RG.A01, str2);
            return new C23954BSr((List) null, (List) C17700kr.A00, 20, false, true);
        }
        daq.A05(C0RG.A00, str2);
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C23577BDq.class, -136130585, 1113445719)) == null) {
            listA0y = C17700kr.A00;
        } else {
            ImmutableList immutableListA0b = ht4A0J.A0b(441445759, C23576BDp.class);
            listA0y = AbstractC22356AkH.A0y(immutableListA0b);
            Iterator it = immutableListA0b.iterator();
            while (it.hasNext()) {
                HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C23575BDo.class, -408318917);
                BRS brsA01 = (ht4A0N == null || (bos = (BOS) AbstractC165607oQ.A0H(ht4A0N, BOS.class, -344296002, -916414434)) == null) ? null : C27830D8m.A01.A01(EnumC25988CMi.LISTVIEW, fbUserSession2, bos, null);
                if (brsA01 != null) {
                    listA0y.add(brsA01);
                }
            }
        }
        return new C23954BSr((List) C17700kr.A00, listA0y, 16, false, listA0y.isEmpty());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0081  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.3wt, X.4Fx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        ?? A0F;
        Object objA0u;
        Object obj;
        Throwable thA00;
        ?? A0y;
        ?? A0y2;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        BOS bos;
        HT4 ht4;
        FbUserSession fbUserSession2 = fbUserSession;
        if (C22613AoX.A03(30, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 30);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            A0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23574BDn.class, null, "MSGAIHomeSearchNullStateListQuery", null, "fbandroid", null, 18748967, 0, 583074335L, 583074335L, false, true));
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, A0F);
                C22613AoX.A01(fbUserSession2, A0F, c22613AoXA00, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                A0F = A0F;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } catch (Throwable th) {
                th = th;
                objA0u = AbstractC22352AkD.A0u(th);
                obj = A0F;
                thA00 = C0AW.A00(objA0u);
                DAQ daq = DAQ.A05;
                if (thA00 != null) {
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            A0F = c22613AoXA00.A02;
            fbUserSession2 = (FbUserSession) c22613AoXA00.A01;
            try {
                C0AX.A01(objA00);
                A0F = A0F;
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                obj = A0F;
                thA00 = C0AW.A00(objA0u);
                DAQ daq2 = DAQ.A05;
                if (thA00 != null) {
                }
            }
        }
        objA0u = (GraphQLResult) objA00;
        obj = A0F;
        thA00 = C0AW.A00(objA0u);
        DAQ daq22 = DAQ.A05;
        if (thA00 != null) {
            daq22.A05(C0RG.A01, obj.toString());
            C17700kr c17700kr = C17700kr.A00;
            return new C23954BSr((List) c17700kr, (List) c17700kr, 16, false, true);
        }
        daq22.A05(C0RG.A00, obj.toString());
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        HT4 ht4A0J3 = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, C23573BDm.class, 293775336, 1607863351);
        if (ht4A0J3 == null || (ht4A0J2 = C18N.A0J(ht4A0J3, C23572BDl.class, -1353646647, 515829091)) == null) {
            A0y = C17700kr.A00;
        } else {
            ImmutableList immutableListA0c = ht4A0J2.A0c(-1623601244, C23571BDk.class, 1502125241);
            A0y = AbstractC22356AkH.A0y(immutableListA0c);
            Iterator it = immutableListA0c.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                BRS brsA01 = (ht4A0V == null || (bos = (BOS) AbstractC165607oQ.A0H(ht4A0V, BOS.class, -344296002, -916414434)) == null) ? null : C27830D8m.A01.A01(EnumC25988CMi.LISTVIEW, fbUserSession2, bos, null);
                if (brsA01 != null) {
                    A0y.add(brsA01);
                }
            }
        }
        if (ht4A0J3 == null || (ht4A0J = C18N.A0J(ht4A0J3, C23570BDj.class, 219918082, 2003542289)) == null) {
            A0y2 = C17700kr.A00;
        } else {
            ImmutableList immutableListA0c2 = ht4A0J.A0c(486567540, C23569BDi.class, 1753745667);
            A0y2 = AbstractC22356AkH.A0y(immutableListA0c2);
            Iterator it2 = immutableListA0c2.iterator();
            while (it2.hasNext()) {
                HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                A0y2.add(new BRZ(ht4A0V2.A0m(), ht4A0V2.A0l(), ht4A0V2.A0t(434195637), 1));
            }
        }
        return new C23954BSr((List) A0y2, (List) A0y, 16, false, A0y.isEmpty());
    }
}
