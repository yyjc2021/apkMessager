package com.facebook.messagerequestssdk.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxMessageRequestsSDKJNI {
    static {
        C20050pB.loadLibrary("mailboxmessagerequestssdkjni");
    }

    public static final native Object dispatchCqlOIJO(int i, int i2, long j, Object obj);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOOOZ(int i, Object obj, Object obj2, Object obj3, boolean z);

    public static final native Object dispatchCqlOOOZ(int i, Object obj, Object obj2, boolean z);

    public static final native void dispatchVOOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    public static final native List getHeaderFields();
}
