package com.facebook.presence.note.p096ui.consumption.suggestedreplies;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1519679d;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BMP;
import p000X.BMQ;
import p000X.BMR;
import p000X.BMS;
import p000X.BT1;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.EnumC94414bQ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NoteSuggestedRepliesFetcher {
    public FbUserSession A00;
    public C273418w A01;

    public static final List A00(GraphQLResult graphQLResult) {
        HT4 ht4A0J;
        HT4 ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, BMR.class, 182660932, 942260878)) == null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0c = ht4A0J.A0c(2065584108, BMQ.class, 149208453);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            HT4 ht4A0O = AbstractC22353AkE.A0O(AbstractC93734aB.A0V(it), BMP.class, -681199062, 127132465, -189027467);
            if (ht4A0O != null) {
                String strA0m = ht4A0O.A0m();
                String strA0k = ht4A0O.A0k();
                if (strA0m != null && strA0k != null) {
                    arrayListA0y.add(new BT1(strA0m, strA0k, 17));
                }
            }
        }
        return arrayListA0y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.4Mx] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C22712AqD c22712AqD;
        C84793wt c84793wt;
        NoteSuggestedRepliesFetcher noteSuggestedRepliesFetcher = this;
        if (C22712AqD.A02(28, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(noteSuggestedRepliesFetcher, interfaceC09350Kg, 28);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C273418w.A0G(noteSuggestedRepliesFetcher.A01);
            FbUserSession fbUserSession = noteSuggestedRepliesFetcher.A00;
            long jA0B = C18N.A0B(AbstractC93734aB.A0o(fbUserSession, 0), 72622051529196471L);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("note_id", String.valueOf(j));
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BMS.class, null, "MessengerNotesSuggestedRepliesForNote", null, "fbandroid", null, 384278101, 0, 1341524814L, 1341524814L, false, true));
            c84793wtA0F.A0B(jA0B);
            c84793wtA0F.A0C(jA0B);
            c84793wtA0F.A0F(true);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
            C22712AqD.A00(noteSuggestedRepliesFetcher, context, c84793wtA0F, c22712AqD, 1);
            objA00 = C5L7.A00(settableFutureA0T, c22712AqD);
            c84793wt = c84793wtA0F;
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                C24750yX.A0E(objA00);
                return A00((GraphQLResult) objA00);
            }
            ?? r7 = (AbstractC91064Mx) c22712AqD.A03;
            noteSuggestedRepliesFetcher = (NoteSuggestedRepliesFetcher) c22712AqD.A01;
            C0AX.A01(objA00);
            c84793wt = r7;
        }
        GraphQLResult graphQLResult = (GraphQLResult) objA00;
        C24750yX.A0F(graphQLResult);
        List listA00 = A00(graphQLResult);
        if (!listA00.isEmpty() || ((AbstractC1519679d) graphQLResult).A01 == EnumC94414bQ.A06) {
            return listA00;
        }
        C1OB c1obA02 = C1O9.A02(noteSuggestedRepliesFetcher.A00);
        ((AbstractC91064Mx) c84793wt).A03 = 0L;
        c84793wt.A04 = 0L;
        SettableFuture settableFutureA06 = c1obA02.A06(c84793wt);
        c22712AqD.A01 = noteSuggestedRepliesFetcher;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 2;
        objA00 = C5L7.A00(settableFutureA06, c22712AqD);
        if (objA00 == c0ay) {
            return c0ay;
        }
        C24750yX.A0E(objA00);
        return A00((GraphQLResult) objA00);
    }
}
