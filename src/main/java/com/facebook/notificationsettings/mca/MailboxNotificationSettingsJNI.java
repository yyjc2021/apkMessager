package com.facebook.notificationsettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxNotificationSettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxnotificationsettingsjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
