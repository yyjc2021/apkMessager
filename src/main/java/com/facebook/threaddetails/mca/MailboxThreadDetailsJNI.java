package com.facebook.threaddetails.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxThreadDetailsJNI {
    static {
        C20050pB.loadLibrary("mailboxthreaddetailsjni");
    }

    public static final native Object dispatchDasmOJOOO(int i, long j, Object obj, Object obj2, Object obj3);

    public static final native void dispatchVIJJOOO(int i, int i2, long j, long j2, Object obj, Object obj2, Object obj3);

    public static final native void dispatchVIJOOO(int i, int i2, long j, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
