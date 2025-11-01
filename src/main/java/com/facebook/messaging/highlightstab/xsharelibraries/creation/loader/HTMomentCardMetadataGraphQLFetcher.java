package com.facebook.messaging.highlightstab.xsharelibraries.creation.loader;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BFR;
import p000X.BFS;
import p000X.BFT;
import p000X.BFU;
import p000X.BFV;
import p000X.BFW;
import p000X.BTH;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C29007Dkx;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class HTMomentCardMetadataGraphQLFetcher {
    public static final HTMomentCardMetadataGraphQLFetcher A00 = new HTMomentCardMetadataGraphQLFetcher();

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        HT4 ht4;
        HT4 ht4A0N;
        String strA0t;
        String strA0t2;
        String strA0t3;
        String str2 = str;
        if (C29007Dkx.A03(18, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 18);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str2, 0);
            graphQlQueryParamSetA0U.A06("card_type", str2);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BFT.class, null, "HTMomentCardMetadataQuery", null, "fbandroid", null, -1837176545, 0, 2656202309L, 2656202309L, false, true));
            c84793wtA0F.A0B(86400L);
            c84793wtA0F.A0C(604800L);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
            C29007Dkx.A00(this, str2, c29007Dkx, 1);
            objA00 = C5L7.A00(settableFutureA0T, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            str2 = (String) c29007Dkx.A02;
            C0AX.A01(objA00);
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0N = AbstractC22360AkL.A0N(ht4, BFS.class, 1876560810, -230081258)) == null) {
            return null;
        }
        HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0N, BFW.class, -1250637918, -1215254593);
        ImmutableList immutableListA0c = ht4A0K.A0c(-1114727767, BFU.class, -900516990);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            if (ht4A0V != null && (strA0t3 = ht4A0V.A0t(816450959)) != null) {
                arrayListA0y.add(strA0t3);
            }
        }
        ImmutableList immutableListA0c2 = ht4A0K.A0c(257123661, BFV.class, -82251962);
        ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0c2);
        Iterator<E> it2 = immutableListA0c2.iterator();
        while (it2.hasNext()) {
            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
            if (ht4A0V2 != null && (strA0t2 = ht4A0V2.A0t(816450959)) != null) {
                arrayListA0y2.add(strA0t2);
            }
        }
        Iterator<E> it3 = AbstractC165607oQ.A0x(ht4A0N, BFR.class, 794063589, -1256013937).iterator();
        while (true) {
            if (!it3.hasNext()) {
                strA0t = null;
                break;
            }
            HT4 ht4A0V3 = AbstractC93734aB.A0V(it3);
            if (ht4A0V3 != null && (strA0t = ht4A0V3.A0t(816450959)) != null) {
                break;
            }
        }
        return new BTH(str2, ht4A0N.A0q(), strA0t, arrayListA0y, arrayListA0y2);
    }
}
