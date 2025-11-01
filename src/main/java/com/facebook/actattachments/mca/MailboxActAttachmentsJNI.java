package com.facebook.actattachments.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxActAttachmentsJNI {
    static {
        C20050pB.loadLibrary("mailboxactattachmentsjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
