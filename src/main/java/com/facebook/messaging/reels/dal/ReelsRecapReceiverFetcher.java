package com.facebook.messaging.reels.dal;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Pending;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC119455kA;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BKT;
import p000X.BKU;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C29008Dky;
import p000X.C2AH;
import p000X.C42811uK;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C66V;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C92434Tx;
import p000X.DI8;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class ReelsRecapReceiverFetcher {
    /* JADX WARN: Removed duplicated region for block: B:48:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, C92434Tx c92434Tx, ReelsRecapReceiverFetcher reelsRecapReceiverFetcher, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        if (C29006Dkw.A02(48, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(reelsRecapReceiverFetcher, interfaceC09350Kg, 48);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UnreadReelModel$ReceiverFetch$Pending unreadReelModel$ReceiverFetch$Pending = (UnreadReelModel$ReceiverFetch$Pending) it.next();
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(69);
                    String str = unreadReelModel$ReceiverFetch$Pending.A03;
                    C24750yX.A0G(str, 0);
                    c58472jeA0H.A0A("post_id", str);
                    arrayListA1R.add(c58472jeA0H);
                }
                AbstractC29061Hl.A06(fbUserSession, 67461);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A07("inputs", C18N.A0d(arrayListA1R));
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BKU.class, null, "MsgrReelsRecapReceiverFetchDeidentifiedQuery", null, "fbandroid", null, 1657962306, 1536, 3108964364L, 3108964364L, false, true));
                c84793wtA0F.A0C(C18N.A0B(C1CO.A03(), 72623267001402706L));
                c84793wtA0F.A0B(C18N.A0B(C1CO.A03(), 72623267001468243L));
                C92434Tx.A00(c92434Tx, c84793wtA0F);
                C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, c84793wtA0F));
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(c2ahA00, c29006DkwA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (BKU) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            C18960nH.A0F("ReelsRecapReceiverFetcher", AbstractC10760Rg.A1C("reels fetch failed with error: ", thA00));
        }
        if (objA0u instanceof C0AK) {
            return null;
        }
        return objA0u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0096 A[LOOP:2: B:95:0x0090->B:97:0x0096, LOOP_END] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, FbUserSession fbUserSession, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        ReelsRecapReceiverFetcher reelsRecapReceiverFetcher;
        Object objA0u;
        Throwable thA00;
        C92434Tx c92434Tx;
        HT4 ht4;
        Map mapA0E;
        if (C29008Dky.A02(21, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 21);
            }
        }
        Object objA0F = c29008Dky.A05;
        Object objA1S = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            if (!list.isEmpty()) {
                try {
                    c29008Dky.A01 = this;
                    C29008Dky.A00(context, fbUserSession, list, c29008Dky, 1);
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c29008Dky);
                    ((C66V) AbstractC22359AkK.A0y(fbUserSession, 66310)).A02(new DI8(c42811uKA0w, 1), null, null, "MSGR_ReelsRecap");
                    objA0F = c42811uKA0w.A0F();
                    if (objA0F != objA1S) {
                        reelsRecapReceiverFetcher = this;
                    }
                } catch (Throwable th) {
                    th = th;
                    reelsRecapReceiverFetcher = this;
                    objA0u = AbstractC22352AkD.A0u(th);
                    thA00 = C0AW.A00(objA0u);
                    if (thA00 != null) {
                    }
                    if (objA0u instanceof C0AK) {
                    }
                    c92434Tx = (C92434Tx) objA0u;
                    if (c92434Tx != null) {
                    }
                    return C17700kr.A00;
                }
                return objA1S;
            }
            return C17700kr.A00;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            list = (List) c29008Dky.A01;
            C0AX.A01(objA0F);
            ht4 = (HT4) objA0F;
            if (ht4 == null) {
                ImmutableList immutableListA0c = ht4.A0c(1997797309, BKT.class, 1694705443);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                Iterator<E> it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (AbstractC22353AkE.A1X((TreeJNI) next)) {
                        arrayListA0y.add(next);
                    }
                }
                mapA0E = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0y));
                Iterator it2 = arrayListA0y.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    mapA0E.put(ht4A0V.A0t(-391211750), ht4A0V.A0t(1825632153));
                }
            } else {
                mapA0E = C05A.A0E();
            }
            objA1S = AnonymousClass177.A1S(list);
            for (UnreadReelModel$ReceiverFetch$Pending unreadReelModel$ReceiverFetch$Pending : list) {
                String strA0c = AnonymousClass001.A0c(unreadReelModel$ReceiverFetch$Pending.A03, mapA0E);
                objA1S.add(new UnreadReelModel$ReceiverFetch$Fetched(unreadReelModel$ReceiverFetch$Pending.A00, unreadReelModel$ReceiverFetch$Pending.A01, unreadReelModel$ReceiverFetch$Pending.A04, unreadReelModel$ReceiverFetch$Pending.A03, strA0c, unreadReelModel$ReceiverFetch$Pending.A02));
            }
            return objA1S;
        }
        list = (List) c29008Dky.A04;
        fbUserSession = (FbUserSession) c29008Dky.A03;
        reelsRecapReceiverFetcher = (ReelsRecapReceiverFetcher) c29008Dky.A01;
        try {
            C0AX.A01(objA0F);
        } catch (Throwable th2) {
            th = th2;
            objA0u = AbstractC22352AkD.A0u(th);
            thA00 = C0AW.A00(objA0u);
            if (thA00 != null) {
            }
            if (objA0u instanceof C0AK) {
            }
            c92434Tx = (C92434Tx) objA0u;
            if (c92434Tx != null) {
            }
            return C17700kr.A00;
        }
        objA0u = (C92434Tx) objA0F;
        thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            C18960nH.A0F("ReelsRecapReceiverFetcher", AbstractC10760Rg.A1C("deidentifiedRequestParams fetch failed with error: ", thA00));
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        c92434Tx = (C92434Tx) objA0u;
        if (c92434Tx != null) {
            c29008Dky.A01 = list;
            c29008Dky.A02 = null;
            c29008Dky.A03 = null;
            c29008Dky.A04 = null;
            c29008Dky.A00 = 2;
            objA0F = A00(fbUserSession, c92434Tx, reelsRecapReceiverFetcher, list, c29008Dky);
            if (objA0F != objA1S) {
                ht4 = (HT4) objA0F;
                if (ht4 == null) {
                }
                objA1S = AnonymousClass177.A1S(list);
                while (r3.hasNext()) {
                }
            }
            return objA1S;
        }
        return C17700kr.A00;
    }
}
