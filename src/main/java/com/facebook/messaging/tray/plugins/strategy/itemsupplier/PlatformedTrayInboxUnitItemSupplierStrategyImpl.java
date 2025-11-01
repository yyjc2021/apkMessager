package com.facebook.messaging.tray.plugins.strategy.itemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import p000X.AbstractC29061Hl;
import p000X.AbstractC35781gb;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C35751gX;

/* loaded from: classes2.dex */
public final class PlatformedTrayInboxUnitItemSupplierStrategyImpl {
    public C35751gX A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;

    public PlatformedTrayInboxUnitItemSupplierStrategyImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        StaticUnitConfig staticUnitConfig = C35751gX.A09;
        this.A00 = AbstractC35781gb.A00(fbUserSession);
        this.A04 = C273318u.A00(68265);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68064);
    }
}
