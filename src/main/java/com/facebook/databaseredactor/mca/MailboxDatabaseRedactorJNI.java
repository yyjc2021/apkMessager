package com.facebook.databaseredactor.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxDatabaseRedactorJNI {
    static {
        C20050pB.loadLibrary("mailboxdatabaseredactorjni");
    }

    public static final native void dispatchVOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
