package com.facebook.messaging.notify.backgroundaccount.graphql;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC1519679d;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BI1;
import p000X.BI2;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C1OB;
import p000X.C29006Dkw;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class BackgroundAccountNotifNuxQueryHelper {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        if (C29006Dkw.A02(44, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 44);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A04(context, fbUserSession, 16586)).A06(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BI1.class, null, "BackgroundAccountNuxStatusQuery", null, "fbandroid", null, -1819602838, 0, 1331382145L, 1331382145L, false, true)));
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA06, c29006DkwA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            BI1 bi1 = (BI1) ((AbstractC1519679d) ((GraphQLResult) objA00)).A03;
            objA0u = Boolean.valueOf(bi1 != null ? bi1.getBooleanValue(1983499613) : true);
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            C18960nH.A0H("BackgroundAccountNotifNuxQueryHelper", "Failed to fetch NUX status", thA00);
        }
        if (C0AW.A00(objA0u) == null) {
            return objA0u;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        Object objA0u;
        if (C29006Dkw.A02(45, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 45);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A04(context, fbUserSession, 16586)).A06(C99824lL.A02(AbstractC93734aB.A0U(), new C84803wu(BI2.class, "UpdateBackgroundAccountNuxStatus", null, null, "fbandroid", 189272997, 0, 906097475L, 906097475L, false, true)));
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA06, c29006DkwA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            BI2 bi2 = (BI2) ((AbstractC1519679d) ((GraphQLResult) objA00)).A03;
            objA0u = Boolean.valueOf(bi2 != null ? bi2.getBooleanValue(1885374878) : false);
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            C18960nH.A0H("BackgroundAccountNotifNuxQueryHelper", "Failed to update NUX status", thA00);
        }
        if (C0AW.A00(objA0u) == null) {
            return objA0u;
        }
        return false;
    }
}
