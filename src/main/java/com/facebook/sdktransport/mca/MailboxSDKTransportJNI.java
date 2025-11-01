package com.facebook.sdktransport.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxSDKTransportJNI {
    static {
        C20050pB.loadLibrary("mailboxsdktransportjni");
    }

    public static final native void dispatchVOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
