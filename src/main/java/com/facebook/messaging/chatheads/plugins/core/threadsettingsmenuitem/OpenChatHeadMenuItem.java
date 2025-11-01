package com.facebook.messaging.chatheads.plugins.core.threadsettingsmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C134996Uv;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C32857FdU;
import p000X.FND;
import p000X.GCL;

/* loaded from: classes7.dex */
public final class OpenChatHeadMenuItem {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public OpenChatHeadMenuItem(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A02 = fbUserSession;
        this.A01 = C273318u.A01(context, 67083);
        this.A00 = C273318u.A01(context, 66325);
    }

    public final GCL A00() {
        return new GCL(FND.A1p, ((C32857FdU) C273418w.A0D(this.A00)).A00());
    }

    public final void A01(C0X0 c0x0, ThreadSummary threadSummary) {
        C24750yX.A0G(c0x0, 2);
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        C134996Uv c134996Uv = (C134996Uv) C273418w.A0D(this.A01);
        c134996Uv.A01.A04(c0x0, this.A02, threadSummary);
    }
}
