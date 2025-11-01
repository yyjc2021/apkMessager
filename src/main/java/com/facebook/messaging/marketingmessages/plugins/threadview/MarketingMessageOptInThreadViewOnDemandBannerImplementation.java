package com.facebook.messaging.marketingmessages.plugins.threadview;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import p000X.C18P;

/* loaded from: classes9.dex */
public final class MarketingMessageOptInThreadViewOnDemandBannerImplementation {
    public int A00;
    public QuickPromotionDefinition A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;

    public MarketingMessageOptInThreadViewOnDemandBannerImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A04 = context;
        this.A05 = fbUserSession;
    }
}
