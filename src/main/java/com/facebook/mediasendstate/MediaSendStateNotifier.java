package com.facebook.mediasendstate;

import com.facebook.msys.mca.Mailbox;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MediaSendStateNotifier {
    static {
        C20050pB.loadLibrary("mediasendstatenotifierjni");
    }

    public static native void mediaSendStateNotifierCleanup(Mailbox mailbox);

    public static native void mediaSendStateNotifierStart(Mailbox mailbox);
}
