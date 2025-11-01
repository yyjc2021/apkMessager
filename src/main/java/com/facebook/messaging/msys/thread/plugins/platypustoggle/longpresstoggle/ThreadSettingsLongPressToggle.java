package com.facebook.messaging.msys.thread.plugins.platypustoggle.longpresstoggle;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes5.dex */
public final class ThreadSettingsLongPressToggle {
    public final C273418w A00;
    public final ThreadKey A01;
    public final FbUserSession A02;

    @NeverInline
    public ThreadSettingsLongPressToggle(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = threadKey;
        this.A00 = C273518x.A00(100596);
    }
}
