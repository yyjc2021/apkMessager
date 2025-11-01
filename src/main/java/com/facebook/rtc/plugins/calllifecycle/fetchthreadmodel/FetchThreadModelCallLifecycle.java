package com.facebook.rtc.plugins.calllifecycle.fetchthreadmodel;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.Executor;
import p000X.AbstractC191298zS;
import p000X.AbstractC29061Hl;
import p000X.C113085Ry;
import p000X.C176478Lv;
import p000X.C190818yd;
import p000X.C191408zd;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C40531pn;
import p000X.C4EB;
import p000X.C5Rw;

/* loaded from: classes5.dex */
public final class FetchThreadModelCallLifecycle {
    public C4EB A00;
    public final C273418w A01;
    public final C273418w A02;
    public final AbstractC191298zS A03;
    public final Context A04;
    public final FbUserSession A05;

    public FetchThreadModelCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A03 = new C191408zd(this, 18);
        this.A01 = C27791Ba.A00(context, 65619);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65715);
    }

    public static final void A00(FetchThreadModelCallLifecycle fetchThreadModelCallLifecycle) {
        ThreadKey threadKey = ((C40531pn) fetchThreadModelCallLifecycle.A02.A00.get()).A05;
        if (threadKey != null) {
            C176478Lv c176478Lv = (C176478Lv) C273318u.A05(fetchThreadModelCallLifecycle.A04, 67088);
            FbUserSession fbUserSession = fetchThreadModelCallLifecycle.A05;
            C113085Ry c113085RyA02 = ((C5Rw) c176478Lv.A01.A00.get()).A02(threadKey);
            c113085RyA02.A02 = true;
            c113085RyA02.A01 = CallerContext.A06(C176478Lv.class);
            C1E6.A0E(new C190818yd(8, threadKey, c176478Lv, fbUserSession), c113085RyA02.A00(), (Executor) c176478Lv.A02.A00.get());
        }
    }
}
