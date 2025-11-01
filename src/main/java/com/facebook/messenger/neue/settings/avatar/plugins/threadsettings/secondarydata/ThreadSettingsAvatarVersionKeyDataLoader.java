package com.facebook.messenger.neue.settings.avatar.plugins.threadsettings.secondarydata;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.C24750yX;
import p000X.C34131G8i;
import p000X.InterfaceC880948m;

/* loaded from: classes9.dex */
public final class ThreadSettingsAvatarVersionKeyDataLoader {
    public InterfaceC880948m A00;
    public final FbUserSession A01;
    public final C34131G8i A02;
    public final AtomicBoolean A03;

    public ThreadSettingsAvatarVersionKeyDataLoader(FbUserSession fbUserSession, C34131G8i c34131G8i) {
        C24750yX.A0G(c34131G8i, 2);
        this.A01 = fbUserSession;
        this.A02 = c34131G8i;
        this.A03 = new AtomicBoolean();
    }
}
