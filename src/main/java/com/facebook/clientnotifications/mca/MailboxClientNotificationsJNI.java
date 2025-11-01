package com.facebook.clientnotifications.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes3.dex */
public class MailboxClientNotificationsJNI {
    static {
        C20050pB.loadLibrary("mailboxclientnotificationsjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOJOO(int i, long j, Object obj, Object obj2);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchCqlOOOOOZ(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z);

    public static final native List getHeaderFields();
}
