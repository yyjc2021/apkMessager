package com.facebook.messaging.marketplace.banner.plugins.marketplacemsysthreadbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.InterfaceC165037nE;

/* loaded from: classes9.dex */
public final class MarketplaceMsysThreadBanner {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final InterfaceC165037nE A03;
    public final AtomicBoolean A04;

    public MarketplaceMsysThreadBanner(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        AbstractC93764aE.A0k(1, context, interfaceC165037nE, fbUserSession);
        this.A00 = context;
        this.A02 = threadKey;
        this.A03 = interfaceC165037nE;
        this.A01 = fbUserSession;
        this.A04 = AbstractC93744aC.A10();
    }
}
