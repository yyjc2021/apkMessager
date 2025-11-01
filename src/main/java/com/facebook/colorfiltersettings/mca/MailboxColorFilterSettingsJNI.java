package com.facebook.colorfiltersettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxColorFilterSettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxcolorfiltersettingsjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOIO(int i, int i2, Object obj);

    public static final native List getHeaderFields();
}
