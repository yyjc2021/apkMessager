package com.facebook.messagingprivacysettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxMessagingPrivacySettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxmessagingprivacysettingsjni");
    }

    public static final native Object dispatchCqlOIO(int i, int i2, Object obj);

    public static final native Object dispatchDasmOIO(int i, int i2, Object obj);

    public static final native Object dispatchDasmOJOZ(int i, long j, Object obj, boolean z);

    public static final native Object dispatchDasmOOZ(int i, Object obj, boolean z);

    public static final native Object dispatchOJOO(int i, long j, Object obj, Object obj2);

    public static final native Object dispatchOOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
