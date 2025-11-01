package com.facebook.newfriendbump.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxNewFriendBumpJNI {
    static {
        C20050pB.loadLibrary("mailboxnewfriendbumpjni");
    }

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
