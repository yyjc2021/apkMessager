package com.facebook.messaging.aibot.plugins.core.threadsettings.aibotprofiledata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC22363AkO;
import p000X.C34131G8i;
import p000X.C4AO;

/* loaded from: classes9.dex */
public final class ThreadSettingsAiBotProfileDataLoader {
    public C4AO A00;
    public final ThreadKey A01;
    public final C34131G8i A02;
    public final AtomicBoolean A03;
    public final Context A04;
    public final FbUserSession A05;

    public ThreadSettingsAiBotProfileDataLoader(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        AbstractC22363AkO.A1U(fbUserSession, context, threadKey, c34131G8i);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A01 = threadKey;
        this.A02 = c34131G8i;
        this.A03 = new AtomicBoolean();
    }
}
