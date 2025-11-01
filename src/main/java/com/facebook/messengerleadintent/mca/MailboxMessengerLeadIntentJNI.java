package com.facebook.messengerleadintent.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxMessengerLeadIntentJNI {
    static {
        C20050pB.loadLibrary("mailboxmessengerleadintentjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
