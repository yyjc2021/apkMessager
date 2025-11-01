package com.facebook.copresence.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxCopresenceJNI {
    static {
        C20050pB.loadLibrary("mailboxcopresencejni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOIIJO(int i, int i2, int i3, long j, Object obj);

    public static final native Object dispatchDasmOO(int i, Object obj);

    public static final native List getHeaderFields();
}
