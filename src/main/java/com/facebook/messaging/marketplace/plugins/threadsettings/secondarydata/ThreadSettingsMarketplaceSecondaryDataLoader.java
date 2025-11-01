package com.facebook.messaging.marketplace.plugins.threadsettings.secondarydata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.C273418w;
import p000X.C34131G8i;
import p000X.F8E;

/* loaded from: classes7.dex */
public final class ThreadSettingsMarketplaceSecondaryDataLoader {
    public F8E A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C34131G8i A03;
    public final AtomicBoolean A04;
    public final AtomicLong A05;
    public final Context A06;
    public final FbUserSession A07;

    public ThreadSettingsMarketplaceSecondaryDataLoader(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        AbstractC22360AkL.A1N(context, c34131G8i);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = c34131G8i;
        this.A05 = new AtomicLong();
        this.A04 = AbstractC93744aC.A10();
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 99121);
    }
}
