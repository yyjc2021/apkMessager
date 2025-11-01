package com.facebook.quickreply.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxQuickReplyJNI {
    static {
        C20050pB.loadLibrary("mailboxquickreplyjni");
    }

    public static final native Object dispatchOJOO(int i, long j, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
