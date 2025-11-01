package com.facebook.catchup.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxCatchUpJNI {
    static {
        C20050pB.loadLibrary("mailboxcatchupjni");
    }

    public static final native Object dispatchCqlOIJJO(int i, int i2, long j, long j2, Object obj);

    public static final native Object dispatchCqlOJJO(int i, long j, long j2, Object obj);

    public static final native List getHeaderFields();
}
