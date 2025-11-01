package com.facebook.inbox.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxInboxJNI {
    static {
        C20050pB.loadLibrary("mailboxinboxjni");
    }

    public static final native Object dispatchCqlOIIIO(int i, int i2, int i3, int i4, Object obj);

    public static final native Object dispatchCqlOIJOO(int i, int i2, long j, Object obj, Object obj2);

    public static final native Object dispatchCqlOJOOOOO(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
