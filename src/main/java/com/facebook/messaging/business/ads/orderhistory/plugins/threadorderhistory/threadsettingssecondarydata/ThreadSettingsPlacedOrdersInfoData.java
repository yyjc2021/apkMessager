package com.facebook.messaging.business.ads.orderhistory.plugins.threadorderhistory.threadsettingssecondarydata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165637oT;
import p000X.C34131G8i;
import p000X.C46795MQg;
import p000X.C46801MQo;

/* loaded from: classes9.dex */
public final class ThreadSettingsPlacedOrdersInfoData {
    public C46795MQg A00;
    public C46801MQo A01;
    public boolean A02;
    public final Context A03;
    public final FbUserSession A04;
    public final ThreadKey A05;
    public final C34131G8i A06;

    public ThreadSettingsPlacedOrdersInfoData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        AbstractC165637oT.A11(1, context, fbUserSession, c34131G8i);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A05 = threadKey;
        this.A06 = c34131G8i;
    }
}
