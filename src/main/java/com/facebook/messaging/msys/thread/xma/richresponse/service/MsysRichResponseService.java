package com.facebook.messaging.msys.thread.xma.richresponse.service;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC1519679d;
import p000X.AbstractC44809L6o;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C9G0;
import p000X.C9G1;
import p000X.C9I0;
import p000X.C9I1;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MsysRichResponseService {
    /* JADX WARN: Removed duplicated region for block: B:73:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C29006Dkw c29006Dkw;
        Object c0ak;
        String strA00;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht42;
        HT4 ht4A0J2;
        if (C29006Dkw.A02(42, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 42);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "message_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9G1.class, null, "RichResponseSignatureQuery", null, "fbandroid", null, -472230597, 0, 4006153058L, 4006153058L, false, true));
                c84793wtA0F.A04 = j;
                ((AbstractC91064Mx) c84793wtA0F).A03 = j;
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
                c29006Dkw.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c29006Dkw);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            c0ak = (GraphQLResult) objA00;
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        boolean z = c0ak instanceof C0AK;
        if (!z) {
            String strA0t = null;
            Object obj = c0ak;
            if (z) {
                obj = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            String strA0t2 = (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (ht4A0J2 = C18N.A0J(ht42, C9G0.class, -1600404570, 514553896)) == null) ? null : ht4A0J2.A0t(-2012413625);
            Object obj2 = c0ak;
            if (z) {
                obj2 = null;
            }
            AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj2;
            if (abstractC1519679d2 != null && (ht4 = (HT4) abstractC1519679d2.A03) != null && (ht4A0J = C18N.A0J(ht4, C9G0.class, -1600404570, 514553896)) != null) {
                strA0t = ht4A0J.A0t(-663982936);
            }
            if (strA0t2 != null && strA0t2.length() != 0 && strA0t != null && strA0t.length() != 0) {
                C9I1 c9i1 = new C9I1();
                c9i1.A01 = strA0t;
                c9i1.A00 = strA0t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c9i1;
            }
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 == null || (strA00 = thA00.getMessage()) == null) {
            strA00 = AbstractC44809L6o.A00(85);
        }
        C9I0 c9i0 = new C9I0();
        c9i0.A00 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9i0;
    }
}
