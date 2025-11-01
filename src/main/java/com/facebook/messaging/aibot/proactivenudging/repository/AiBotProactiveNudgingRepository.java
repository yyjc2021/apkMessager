package com.facebook.messaging.aibot.proactivenudging.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC1519679d;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C23466B9j;
import p000X.C23467B9k;
import p000X.C23468B9l;
import p000X.C23469B9m;
import p000X.C29006Dkw;
import p000X.C29009Dkz;
import p000X.C5L7;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class AiBotProactiveNudgingRepository {
    public Context A00;
    public FbUserSession A01;

    /* JADX WARN: Removed duplicated region for block: B:48:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        HT4 ht4;
        TreeJNI treeJNIA0L;
        if (C29006Dkw.A02(0, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Boolean.valueOf(z), "enabled");
                C06T.A00(c06tA0Q, str, "thread_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "params");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23469B9m.class, "GenAIUpdateAIInitiatedMessagingEnabled", null, null, "fbandroid", 1558139543, 0, 973327043L, 973327043L, false, true)));
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c29006DkwA00);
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
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        return Boolean.valueOf((abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht4.A0L(-255710074, C23468B9l.class, -2089001775)) == null) ? false : AbstractC22353AkE.A1X(treeJNIA0L));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        TreeJNI treeJNIA0L;
        if (C29009Dkz.A03(49, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 49);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "MESSENGER", "platform");
                C06T.A00(c06tA0Q, Boolean.valueOf(z), "force_nudge");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "params");
                objA00 = C29009Dkz.A00(this.A01, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23467B9k.class, "GenAIProactiveNudge", null, null, "fbandroid", 921115540, 0, 2882176439L, 2882176439L, false, true)), c29009DkzA01);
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
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        return Boolean.valueOf((abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht4.A0L(-2076489667, C23466B9j.class, 1437275390)) == null) ? false : AbstractC22353AkE.A1X(treeJNIA0L));
    }
}
