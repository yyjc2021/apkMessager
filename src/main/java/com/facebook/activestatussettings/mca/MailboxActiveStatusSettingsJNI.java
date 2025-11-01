package com.facebook.activestatussettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxActiveStatusSettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxactivestatussettingsjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
