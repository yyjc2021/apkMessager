package com.facebook.messaging.business.plugins.suggestasyoutype.composerlifecyclewatcher;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22363AkO;
import p000X.AbstractC90674Kz;
import p000X.C41863Jqj;
import p000X.EBB;

/* loaded from: classes8.dex */
public final class SAYTComposerLifecycleWatcher {
    public final FbUserSession A00;
    public final C41863Jqj A01;
    public final EBB A02;
    public final Context A03;

    @NeverInline
    public SAYTComposerLifecycleWatcher(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, EBB ebb) {
        AbstractC22363AkO.A1U(abstractC90674Kz, ebb, fbUserSession, context);
        this.A02 = ebb;
        this.A00 = fbUserSession;
        this.A03 = context;
        this.A01 = C41863Jqj.A00(context, fbUserSession, abstractC90674Kz);
    }
}
