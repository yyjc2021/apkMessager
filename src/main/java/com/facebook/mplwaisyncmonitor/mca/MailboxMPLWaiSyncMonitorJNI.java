package com.facebook.mplwaisyncmonitor.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxMPLWaiSyncMonitorJNI {
    static {
        C20050pB.loadLibrary("mailboxmplwaisyncmonitorjni");
    }

    public static final native void dispatchVIIOOZ(int i, int i2, int i3, Object obj, Object obj2, boolean z);

    public static final native List getHeaderFields();
}
