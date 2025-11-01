package com.facebook.messaging.translation.piiredaction;

import p000X.C20050pB;
import p000X.C203329kb;

/* loaded from: classes5.dex */
public final class PiiRedaction {
    public static final C203329kb Companion = new C203329kb();

    static {
        C20050pB.loadLibrary("piiredaction");
    }

    public static final native String getRedactedMessage(String str, String str2);

    public static final native String getTranslatedMessageWithRedactedContent(String str, String str2);
}
