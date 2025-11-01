package com.facebook.composermenu.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes3.dex */
public class MailboxComposerMenuJNI {
    static {
        C20050pB.loadLibrary("mailboxcomposermenujni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
