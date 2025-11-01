package com.facebook.threadlist.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxThreadListJNI {
    static {
        C20050pB.loadLibrary("mailboxthreadlistjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
