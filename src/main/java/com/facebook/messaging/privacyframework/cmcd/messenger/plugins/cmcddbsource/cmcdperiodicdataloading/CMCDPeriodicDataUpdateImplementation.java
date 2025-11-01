package com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcdperiodicdataloading;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C273418w;
import p000X.C273518x;
import p000X.RunnableC21610ATi;

/* loaded from: classes5.dex */
public final class CMCDPeriodicDataUpdateImplementation {
    public final Handler A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Runnable A03;
    public final Context A04;

    @NeverInline
    public CMCDPeriodicDataUpdateImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A04 = context;
        this.A02 = C273518x.A00(69229);
        this.A00 = AnonymousClass001.A09();
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 98354);
        this.A03 = new RunnableC21610ATi(this);
    }
}
