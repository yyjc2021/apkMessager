package com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsactionbutton;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AnonymousClass001;
import p000X.C209469xc;
import p000X.C273518x;
import p000X.EnumC34141dR;
import p000X.ViewOnClickListenerC34508Gag;

/* loaded from: classes11.dex */
public final class ThreadSettingsNicknamesActionButton {
    public FbUserSession A00;
    public ThreadSummary A01;

    public final C209469xc A00() {
        if (this.A01 != null) {
            return new C209469xc(null, new ViewOnClickListenerC34508Gag(C273518x.A00(100075), this, 21), EnumC34141dR.A3X, 2132034432, 2132034432, true, false, false);
        }
        throw AnonymousClass001.A0O();
    }
}
