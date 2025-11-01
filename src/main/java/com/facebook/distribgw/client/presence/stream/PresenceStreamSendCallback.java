package com.facebook.distribgw.client.presence.stream;

import p000X.C24750yX;
import p000X.C52978Pwg;

/* loaded from: classes10.dex */
public final class PresenceStreamSendCallback {
    public static final C52978Pwg Companion = new C52978Pwg();
    public static final String TAG = "PresenceStreamSendCallback";

    public final void onMessageAcked() {
    }

    public final void onSendFailure(String str) {
        C24750yX.A0G(str, 0);
    }
}
