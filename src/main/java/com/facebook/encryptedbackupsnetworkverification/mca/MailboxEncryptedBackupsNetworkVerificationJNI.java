package com.facebook.encryptedbackupsnetworkverification.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxEncryptedBackupsNetworkVerificationJNI {
    static {
        C20050pB.loadLibrary("mailboxencryptedbackupsnetworkverificationjni");
    }

    public static final native void dispatchVOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native List getHeaderFields();
}
