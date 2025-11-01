package com.facebook.clientnotificationssilentpush.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxClientNotificationsSilentPushJNI {
    static {
        C20050pB.loadLibrary("mailboxclientnotificationssilentpushjni");
    }

    public static final native Object dispatchCqlOOOOOOZ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z);

    public static final native List getHeaderFields();
}
