package com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC46997MZt;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C31605EpU;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.EnumC32491FMj;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class SafetyInterventionsSyncEngine {
    public final C273418w A00 = C273318u.A00(99692);

    /* JADX WARN: Removed duplicated region for block: B:42:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, long j, boolean z) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(28, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 28);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C02M.A05("SafetyInterventionsSyncEngine.fetchInterventions", -625994205);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("other_user_id", String.valueOf(j));
                ImmutableList immutableListM413of = ImmutableList.m413of((Object) EnumC32491FMj.ABOVE_COMPOSER_BANNER.toString(), (Object) EnumC32491FMj.BOTTOM_SHEET.toString(), (Object) EnumC32491FMj.COMPOSER_BLOCK.toString());
                C24750yX.A0C(immutableListM413of);
                graphQlQueryParamSetA0U.A07("supported_components", immutableListM413of);
                graphQlQueryParamSetA0U.A07("exclude_interventions", C18N.A0c());
                graphQlQueryParamSetA0U.A06("thread_id", str);
                graphQlQueryParamSetA0U.A04("users_connected", Boolean.valueOf(z));
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31605EpU.class, null, "MsgrSafetyInterventionsQuery", null, "fbandroid", null, -1319025038, 0, 3340526874L, 3340526874L, false, true));
                TimeUnit timeUnit = TimeUnit.MINUTES;
                C273418w.A0D(this.A00);
                C1BN.A0A();
                long seconds = timeUnit.toSeconds(C18N.A0A(C1DO.A0A, C1CO.A03(), z ? 72621583374418706L : 72621583373435664L));
                c84793wtA0F.A0C(seconds);
                c84793wtA0F.A0B(seconds);
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
                c23000AvB.A00 = 1;
                objA00 = AbstractC46997MZt.A00(settableFutureA0T, c23000AvB);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            C24750yX.A0E(objA00);
            C02M.A00(311544553);
            return objA00;
        } catch (Throwable th) {
            C02M.A00(-1963952769);
            throw th;
        }
    }
}
