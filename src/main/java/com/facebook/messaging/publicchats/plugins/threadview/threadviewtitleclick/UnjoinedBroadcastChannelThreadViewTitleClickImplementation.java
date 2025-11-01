package com.facebook.messaging.publicchats.plugins.threadview.threadviewtitleclick;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C60U;

/* loaded from: classes5.dex */
public final class UnjoinedBroadcastChannelThreadViewTitleClickImplementation {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final C60U A04;
    public final FbUserSession A05;

    @NeverInline
    public UnjoinedBroadcastChannelThreadViewTitleClickImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u) {
        C18Q.A0W(fbUserSession, context, threadKey);
        this.A05 = fbUserSession;
        this.A00 = context;
        this.A03 = threadKey;
        this.A04 = c60u;
        this.A01 = C273318u.A00(68575);
        this.A02 = C273518x.A00(68126);
    }
}
