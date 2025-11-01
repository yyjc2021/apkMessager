package com.facebook.lightweightchannelcheck.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxLightweightChannelCheckJNI {
    static {
        C20050pB.loadLibrary("mailboxlightweightchannelcheckjni");
    }

    public static final native void dispatchVIOO(int i, int i2, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
