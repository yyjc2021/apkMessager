package com.facebook.channelhealth.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxChannelHealthJNI {
    static {
        C20050pB.loadLibrary("mailboxchannelhealthjni");
    }

    public static final native void dispatchVIIOO(int i, int i2, int i3, Object obj, Object obj2);

    public static final native void dispatchVO(int i, Object obj);

    public static final native void dispatchVOZ(int i, Object obj, boolean z);

    public static final native List getHeaderFields();
}
