package com.facebook.advancedcryptostaging.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxAdvancedCryptoStagingJNI {
    static {
        C20050pB.loadLibrary("mailboxadvancedcryptostagingjni");
    }

    public static final native Object dispatchCqlOJOO(int i, long j, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
