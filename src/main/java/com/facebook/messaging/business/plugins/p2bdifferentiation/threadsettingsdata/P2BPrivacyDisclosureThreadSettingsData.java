package com.facebook.messaging.business.plugins.p2bdifferentiation.threadsettingsdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.C18P;
import p000X.C34131G8i;

/* loaded from: classes9.dex */
public final class P2BPrivacyDisclosureThreadSettingsData {
    public ListenableFuture A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final C34131G8i A04;

    public P2BPrivacyDisclosureThreadSettingsData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        C18P.A1J(context, c34131G8i);
        this.A01 = context;
        this.A03 = threadKey;
        this.A04 = c34131G8i;
        this.A02 = fbUserSession;
    }
}
