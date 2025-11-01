package com.facebook.proactivewarningsnoncore.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxProactiveWarningsNonCoreJNI {
    static {
        C20050pB.loadLibrary("mailboxproactivewarningsnoncorejni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
