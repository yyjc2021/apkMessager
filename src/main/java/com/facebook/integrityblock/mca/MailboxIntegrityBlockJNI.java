package com.facebook.integrityblock.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxIntegrityBlockJNI {
    static {
        C20050pB.loadLibrary("mailboxintegrityblockjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
