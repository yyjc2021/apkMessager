package com.facebook.messagingadsattributionv2.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxMessagingAdsAttributionV2JNI {
    static {
        C20050pB.loadLibrary("mailboxmessagingadsattributionv2jni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
