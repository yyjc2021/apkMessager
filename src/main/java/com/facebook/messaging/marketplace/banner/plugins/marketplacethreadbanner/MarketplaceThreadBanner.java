package com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C58462jc;
import p000X.C95214d3;
import p000X.ECG;

/* loaded from: classes9.dex */
public final class MarketplaceThreadBanner {
    public C58462jc A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C95214d3 A03;
    public final C0M4 A04;
    public final C0M4 A05 = ECG.A0B();
    public final Context A06;

    public MarketplaceThreadBanner(FbUserSession fbUserSession, Context context) {
        this.A06 = context;
        this.A02 = fbUserSession;
        this.A04 = AbstractC22352AkD.A0J(context, 131589);
        this.A03 = (C95214d3) AbstractC272018e.A07(context, 49455);
    }
}
