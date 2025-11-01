package com.facebook.threadcapability.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxThreadCapabilityJNI {
    static {
        C20050pB.loadLibrary("mailboxthreadcapabilityjni");
    }

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
