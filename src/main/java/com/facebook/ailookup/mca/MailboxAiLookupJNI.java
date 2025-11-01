package com.facebook.ailookup.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxAiLookupJNI {
    static {
        C20050pB.loadLibrary("mailboxailookupjni");
    }

    public static final native Object dispatchDasmOJJOOOOO(int i, long j, long j2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native List getHeaderFields();
}
