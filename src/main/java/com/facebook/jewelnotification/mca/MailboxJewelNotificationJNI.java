package com.facebook.jewelnotification.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxJewelNotificationJNI {
    static {
        C20050pB.loadLibrary("mailboxjewelnotificationjni");
    }

    public static final native Object dispatchCqlOIJJOOOOZ(int i, int i2, long j, long j2, Object obj, Object obj2, Object obj3, Object obj4, boolean z);

    public static final native Object dispatchCqlOIJJOOZ(int i, int i2, long j, long j2, Object obj, Object obj2, boolean z);

    public static final native Object dispatchCqlOIJO(int i, int i2, long j, Object obj);

    public static final native Object dispatchCqlOJJO(int i, long j, long j2, Object obj);

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchOJOO(int i, long j, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
