package com.facebook.messaging.quicksnap.appjob;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C272118f;

/* loaded from: classes4.dex */
public final class MsgrQuicksnapAppJob {
    public static final void A00(Function1 function1, Function2 function2) {
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        if (C24750yX.areEqual(fbUserSessionA02, C19p.A07) || !((Boolean) function2.invoke(C272118f.A01(68148), fbUserSessionA02)).booleanValue()) {
            return;
        }
        function1.invoke(fbUserSessionA02);
    }
}
