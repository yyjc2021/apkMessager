package com.facebook.accountsyncedfields.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxAccountSyncedFieldsJNI {
    static {
        C20050pB.loadLibrary("mailboxaccountsyncedfieldsjni");
    }

    public static final native Object dispatchDasmOO(int i, Object obj);

    public static final native Object dispatchOJOO(int i, long j, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
