package com.facebook.localstoragemanagement.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxLocalStorageManagementJNI {
    static {
        C20050pB.loadLibrary("mailboxlocalstoragemanagementjni");
    }

    public static final native void dispatchVIOOZ(int i, int i2, Object obj, Object obj2, boolean z);

    public static final native List getHeaderFields();
}
