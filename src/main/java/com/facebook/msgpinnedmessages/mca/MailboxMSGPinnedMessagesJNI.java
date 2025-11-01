package com.facebook.msgpinnedmessages.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxMSGPinnedMessagesJNI {
    static {
        C20050pB.loadLibrary("mailboxmsgpinnedmessagesjni");
    }

    public static final native Object dispatchCqlOIJO(int i, int i2, long j, Object obj);

    public static final native Object dispatchCqlOJJO(int i, long j, long j2, Object obj);

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOIJJJOO(int i, int i2, long j, long j2, long j3, Object obj, Object obj2);

    public static final native Object dispatchDasmOIJJOO(int i, int i2, long j, long j2, Object obj, Object obj2);

    public static final native Object dispatchDasmOIOOOOO(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native Object dispatchOIJOO(int i, int i2, long j, Object obj, Object obj2);

    public static final native void dispatchVIJJJO(int i, int i2, long j, long j2, long j3, Object obj);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
