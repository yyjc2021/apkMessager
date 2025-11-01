package com.facebook.threadactionsystemlist.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxThreadActionSystemListJNI {
    static {
        C20050pB.loadLibrary("mailboxthreadactionsystemlistjni");
    }

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
