package com.facebook.threadmembers.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxThreadMembersJNI {
    static {
        C20050pB.loadLibrary("mailboxthreadmembersjni");
    }

    public static final native Object dispatchDasmOIJOZ(int i, int i2, long j, Object obj, boolean z);

    public static final native Object dispatchDasmOJJOO(int i, long j, long j2, Object obj, Object obj2);

    public static final native Object dispatchDasmOJJOZ(int i, long j, long j2, Object obj, boolean z);

    public static final native Object dispatchDasmOJOO(int i, long j, Object obj, Object obj2);

    public static final native Object dispatchDasmOJOOO(int i, long j, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
