package com.facebook.cutoverinternal.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxCutoverInternalJNI {
    static {
        C20050pB.loadLibrary("mailboxcutoverinternaljni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
