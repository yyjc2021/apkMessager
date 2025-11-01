package com.facebook.messaging.media.mediasendmonitor.plugins.lifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18N;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class MediaSendMonitorMsysLifecyclePluginImpl {
    public Mailbox A00;
    public final FbUserSession A02;
    public final C273418w A04 = C273518x.A00(132727);
    public final Context A01 = C18N.A0D();
    public final C273418w A03 = C273518x.A00(132724);

    @NeverInline
    public MediaSendMonitorMsysLifecyclePluginImpl(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
    }
}
