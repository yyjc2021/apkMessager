package com.facebook.threadattachments.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxThreadAttachmentsJNI {
    static {
        C20050pB.loadLibrary("mailboxthreadattachmentsjni");
    }

    public static final native Object dispatchDasmOIJO(int i, int i2, long j, Object obj);

    public static final native List getHeaderFields();
}
