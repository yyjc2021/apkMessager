package com.facebook.orcaphoneconnection.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxOrcaPhoneConnectionJNI {
    static {
        C20050pB.loadLibrary("mailboxorcaphoneconnectionjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
