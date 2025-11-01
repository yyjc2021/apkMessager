package com.facebook.messaging.payments.plugins.core.threadsettingssecondarydata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC22363AkO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34131G8i;

/* loaded from: classes9.dex */
public final class ThreadSettingsPaymentInfoData {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final C34131G8i A04;
    public final Context A05;

    public ThreadSettingsPaymentInfoData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        AbstractC22363AkO.A1U(context, threadKey, c34131G8i, fbUserSession);
        this.A05 = context;
        this.A03 = threadKey;
        this.A04 = c34131G8i;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(131351);
    }
}
