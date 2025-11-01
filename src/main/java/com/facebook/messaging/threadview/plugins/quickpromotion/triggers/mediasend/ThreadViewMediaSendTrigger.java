package com.facebook.messaging.threadview.plugins.quickpromotion.triggers.mediasend;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18Q;
import p000X.C22443Alj;
import p000X.OTw;

/* loaded from: classes9.dex */
public final class ThreadViewMediaSendTrigger {
    public OTw A00;
    public final AbstractC90674Kz A01;
    public final C0K4 A02;
    public final Context A03;
    public final FbUserSession A04;

    public ThreadViewMediaSendTrigger(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        C18Q.A0W(fbUserSession, abstractC90674Kz, context);
        this.A04 = fbUserSession;
        this.A01 = abstractC90674Kz;
        this.A03 = context;
        this.A02 = AnonymousClass016.A00(C0RG.A0C, new C22443Alj(this, 18));
    }
}
