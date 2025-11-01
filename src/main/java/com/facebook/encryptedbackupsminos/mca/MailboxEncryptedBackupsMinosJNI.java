package com.facebook.encryptedbackupsminos.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxEncryptedBackupsMinosJNI {
    static {
        C20050pB.loadLibrary("mailboxencryptedbackupsminosjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchDasmOIIIOOOOO(int i, int i2, int i3, int i4, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native Object dispatchOOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
