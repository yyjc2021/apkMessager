package com.facebook.extendedreactions.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxExtendedReactionsJNI {
    static {
        C20050pB.loadLibrary("mailboxextendedreactionsjni");
    }

    public static final native Object dispatchDasmOJJJOO(int i, long j, long j2, long j3, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
