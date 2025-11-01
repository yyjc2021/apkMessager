package com.facebook.proactivewarnings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxProactiveWarningsJNI {
    static {
        C20050pB.loadLibrary("mailboxproactivewarningsjni");
    }

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOJOOO(int i, long j, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
