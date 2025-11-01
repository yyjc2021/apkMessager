package com.facebook.orcathreadsettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxOrcaThreadSettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxorcathreadsettingsjni");
    }

    public static final native Object dispatchOIJJOOO(int i, int i2, long j, long j2, Object obj, Object obj2, Object obj3);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
