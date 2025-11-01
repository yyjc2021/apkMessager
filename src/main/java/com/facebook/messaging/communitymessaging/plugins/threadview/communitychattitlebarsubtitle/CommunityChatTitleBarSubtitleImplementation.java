package com.facebook.messaging.communitymessaging.plugins.threadview.communitychattitlebarsubtitle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC90674Kz;
import p000X.C186608qJ;
import p000X.C24750yX;
import p000X.C33901cz;

/* loaded from: classes5.dex */
public final class CommunityChatTitleBarSubtitleImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final AbstractC90674Kz A02;
    public final ThreadSummary A03;
    public final C33901cz A04;
    public final Function1 A05;

    public CommunityChatTitleBarSubtitleImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadSummary threadSummary, C33901cz c33901cz) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c33901cz, 2);
        C24750yX.A0G(abstractC90674Kz, 4);
        C24750yX.A0G(fbUserSession, 5);
        this.A00 = context;
        this.A04 = c33901cz;
        this.A03 = threadSummary;
        this.A02 = abstractC90674Kz;
        this.A01 = fbUserSession;
        this.A05 = new C186608qJ(this, 35);
    }
}
