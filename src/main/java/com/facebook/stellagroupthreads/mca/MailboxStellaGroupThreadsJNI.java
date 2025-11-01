package com.facebook.stellagroupthreads.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxStellaGroupThreadsJNI {
    static {
        C20050pB.loadLibrary("mailboxstellagroupthreadsjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
