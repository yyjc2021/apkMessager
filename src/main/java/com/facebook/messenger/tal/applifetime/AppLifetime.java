package com.facebook.messenger.tal.applifetime;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.System;
import p000X.C20050pB;
import p000X.C50432Kb;

/* loaded from: classes2.dex */
public final class AppLifetime {
    public static final AppLifetime INSTANCE = new AppLifetime();
    public static boolean isStarted;

    static {
        synchronized (C50432Kb.class) {
            if (!C50432Kb.A00) {
                C20050pB.loadLibrary("messengerapplifetimejni");
                C50432Kb.A00 = true;
            }
        }
    }

    public static final native void appEndNative(System system);

    public static final native void appStartNative(System system, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    public static final native void mailboxDeleteNative(System system);

    public static final native void mailboxInitNative(System system, Mailbox mailbox);
}
