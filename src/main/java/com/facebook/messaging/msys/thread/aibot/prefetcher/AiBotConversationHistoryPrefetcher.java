package com.facebook.messaging.msys.thread.aibot.prefetcher;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BH8;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18O;
import p000X.C29006Dkw;
import p000X.C5L7;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.EnumC84823wx;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class AiBotConversationHistoryPrefetcher {
    public static final AiBotConversationHistoryPrefetcher A00 = new AiBotConversationHistoryPrefetcher();

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(38, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 38);
            }
        }
        Object obj = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadKey), "thread_id"), graphQlQueryParamSetA0U, "data");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BH8.class, "AiBotFetchConversationHistoryMutation", null, null, "fbandroid", 1610295495, 0, 3608881651L, 3608881651L, false, true));
                c99824lLA02.A08 = EnumC84823wx.A03;
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c99824lLA02);
                c29006DkwA00.A00 = 1;
                if (C5L7.A00(settableFutureA0T, c29006DkwA00) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
        } catch (Throwable th) {
            C0AX.A00(th);
        }
        return C0Es.A00;
    }
}
