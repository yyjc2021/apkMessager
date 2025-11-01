package com.facebook.globaldeletesettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxGlobalDeleteSettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxglobaldeletesettingsjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
