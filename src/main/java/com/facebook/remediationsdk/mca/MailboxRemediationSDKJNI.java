package com.facebook.remediationsdk.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxRemediationSDKJNI {
    static {
        C20050pB.loadLibrary("mailboxremediationsdkjni");
    }

    public static final native List getHeaderFields();
}
