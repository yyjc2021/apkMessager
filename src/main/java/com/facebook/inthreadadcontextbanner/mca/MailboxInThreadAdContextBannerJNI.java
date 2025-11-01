package com.facebook.inthreadadcontextbanner.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxInThreadAdContextBannerJNI {
    static {
        C20050pB.loadLibrary("mailboxinthreadadcontextbannerjni");
    }

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
