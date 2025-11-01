package com.facebook.messaging.threadview.plugins.community.joinchannel;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.InterfaceC1519378y;

/* loaded from: classes5.dex */
public final class CommunityChannelJoinNavigationThreadViewLifecycle {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC1519378y A04;
    public final Context A05;

    public CommunityChannelJoinNavigationThreadViewLifecycle(Context context, FbUserSession fbUserSession, InterfaceC1519378y interfaceC1519378y) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(interfaceC1519378y, 3);
        this.A01 = fbUserSession;
        this.A05 = context;
        this.A04 = interfaceC1519378y;
        this.A02 = C27791Ba.A00(context, 65619);
        this.A03 = C273518x.A00(66917);
    }
}
