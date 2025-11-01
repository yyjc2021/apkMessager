package com.facebook.usercontrols.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxUserControlsJNI {
    static {
        C20050pB.loadLibrary("mailboxusercontrolsjni");
    }

    public static final native Object dispatchCqlOIJO(int i, int i2, long j, Object obj);

    public static final native Object dispatchDasmOIJO(int i, int i2, long j, Object obj);

    public static final native List getHeaderFields();
}
