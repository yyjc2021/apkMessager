package com.facebook.frx.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxFRXJNI {
    static {
        C20050pB.loadLibrary("mailboxfrxjni");
    }

    public static final native Object dispatchCqlOIJO(int i, int i2, long j, Object obj);

    public static final native List getHeaderFields();
}
