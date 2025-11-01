package com.facebook.advancedcryptotransportcorecrypto.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxAdvancedCryptoTransportCoreCryptoJNI {
    static {
        C20050pB.loadLibrary("mailboxadvancedcryptotransportcorecryptojni");
    }

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native List getHeaderFields();
}
