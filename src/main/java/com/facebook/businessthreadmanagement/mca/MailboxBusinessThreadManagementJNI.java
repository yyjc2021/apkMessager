package com.facebook.businessthreadmanagement.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxBusinessThreadManagementJNI {
    static {
        C20050pB.loadLibrary("mailboxbusinessthreadmanagementjni");
    }

    public static final native Object dispatchDasmOJJO(int i, long j, long j2, Object obj);

    public static final native Object dispatchDasmOJOO(int i, long j, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
