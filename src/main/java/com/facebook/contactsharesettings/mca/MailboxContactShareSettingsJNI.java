package com.facebook.contactsharesettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxContactShareSettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxcontactsharesettingsjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOIO(int i, int i2, Object obj);

    public static final native Object dispatchDasmOO(int i, Object obj);

    public static final native Object dispatchDasmOOZ(int i, Object obj, boolean z);

    public static final native List getHeaderFields();
}
