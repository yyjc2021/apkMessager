package com.facebook.pinnedthreads.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxPinnedThreadsJNI {
    static {
        C20050pB.loadLibrary("mailboxpinnedthreadsjni");
    }

    public static final native Object dispatchDasmOJJO(int i, long j, long j2, Object obj);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
