package com.facebook.messaging.communitymessaging.plugins.channellist.quickpromotioninterstitial;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC93764aE;
import p000X.C0X0;

/* loaded from: classes6.dex */
public final class QuickPromotionFolderInterstitialImplementation {
    public final Context A00;
    public final C0X0 A01;
    public final LifecycleOwner A02;
    public final FbUserSession A03;

    public QuickPromotionFolderInterstitialImplementation(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        AbstractC93764aE.A0k(1, context, c0x0, lifecycleOwner);
        this.A00 = context;
        this.A03 = fbUserSession;
        this.A01 = c0x0;
        this.A02 = lifecycleOwner;
    }
}
