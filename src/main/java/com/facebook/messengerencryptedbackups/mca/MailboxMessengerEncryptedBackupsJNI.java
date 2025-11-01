package com.facebook.messengerencryptedbackups.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxMessengerEncryptedBackupsJNI {
    static {
        C20050pB.loadLibrary("mailboxmessengerencryptedbackupsjni");
    }

    public static final native void dispatchVIOOOOZZ(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native void dispatchVOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native void dispatchVOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native List getHeaderFields();
}
