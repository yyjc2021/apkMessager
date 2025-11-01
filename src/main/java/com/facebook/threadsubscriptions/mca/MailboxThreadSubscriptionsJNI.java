package com.facebook.threadsubscriptions.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxThreadSubscriptionsJNI {
    static {
        C20050pB.loadLibrary("mailboxthreadsubscriptionsjni");
    }

    public static final native Object dispatchDasmOJJJJJO(int i, long j, long j2, long j3, long j4, long j5, Object obj);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOJOO(int i, long j, Object obj, Object obj2);

    public static final native Object dispatchOJOO(int i, long j, Object obj, Object obj2);

    public static final native Object dispatchOJOOO(int i, long j, Object obj, Object obj2, Object obj3);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
