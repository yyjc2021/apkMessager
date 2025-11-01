package com.facebook.userprefsstring.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxUserPrefsStringJNI {
    static {
        C20050pB.loadLibrary("mailboxuserprefsstringjni");
    }

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchDasmOOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
