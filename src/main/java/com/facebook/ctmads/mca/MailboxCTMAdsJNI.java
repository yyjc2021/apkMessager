package com.facebook.ctmads.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxCTMAdsJNI {
    static {
        C20050pB.loadLibrary("mailboxctmadsjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOJJO(int i, long j, long j2, Object obj);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native void dispatchVOOOOZZ(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2);

    public static final native List getHeaderFields();
}
