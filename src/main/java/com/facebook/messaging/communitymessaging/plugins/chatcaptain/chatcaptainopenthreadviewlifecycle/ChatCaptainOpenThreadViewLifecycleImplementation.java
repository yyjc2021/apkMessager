package com.facebook.messaging.communitymessaging.plugins.chatcaptain.chatcaptainopenthreadviewlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.InterfaceC1519378y;
import p000X.InterfaceC165037nE;

/* loaded from: classes5.dex */
public final class ChatCaptainOpenThreadViewLifecycleImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC165037nE A02;
    public final InterfaceC1519378y A03;
    public final Context A04;

    public ChatCaptainOpenThreadViewLifecycleImplementation(Context context, FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE, InterfaceC1519378y interfaceC1519378y) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(interfaceC1519378y, 3);
        C24750yX.A0G(interfaceC165037nE, 4);
        this.A00 = fbUserSession;
        this.A04 = context;
        this.A03 = interfaceC1519378y;
        this.A02 = interfaceC165037nE;
        this.A01 = C273318u.A00(83048);
    }
}
