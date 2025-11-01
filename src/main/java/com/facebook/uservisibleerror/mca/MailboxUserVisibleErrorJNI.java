package com.facebook.uservisibleerror.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxUserVisibleErrorJNI {
    static {
        C20050pB.loadLibrary("mailboxuservisibleerrorjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchOOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
