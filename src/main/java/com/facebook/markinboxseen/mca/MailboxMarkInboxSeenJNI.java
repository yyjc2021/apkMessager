package com.facebook.markinboxseen.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxMarkInboxSeenJNI {
    static {
        C20050pB.loadLibrary("mailboxmarkinboxseenjni");
    }

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
