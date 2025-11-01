package com.facebook.messagecounts.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxMessageCountsJNI {
    static {
        C20050pB.loadLibrary("mailboxmessagecountsjni");
    }

    public static final native Object dispatchCqlOJJO(int i, long j, long j2, Object obj);

    public static final native List getHeaderFields();
}
