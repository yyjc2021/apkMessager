package com.facebook.communitymessagingpresence.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxCommunityMessagingPresenceJNI {
    static {
        C20050pB.loadLibrary("mailboxcommunitymessagingpresencejni");
    }

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchDasmOIJJO(int i, int i2, long j, long j2, Object obj);

    public static final native Object dispatchDasmOOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
