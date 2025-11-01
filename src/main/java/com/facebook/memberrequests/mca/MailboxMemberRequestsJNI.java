package com.facebook.memberrequests.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxMemberRequestsJNI {
    static {
        C20050pB.loadLibrary("mailboxmemberrequestsjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native void dispatchVJOOOZ(int i, long j, Object obj, Object obj2, Object obj3, boolean z);

    public static final native void dispatchVJOOZ(int i, long j, Object obj, Object obj2, boolean z);

    public static final native List getHeaderFields();
}
