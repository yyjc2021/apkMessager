package com.facebook.replyreminderdigest.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxReplyReminderDigestJNI {
    static {
        C20050pB.loadLibrary("mailboxreplyreminderdigestjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchCqlOOOZ(int i, Object obj, Object obj2, boolean z);

    public static final native List getHeaderFields();
}
