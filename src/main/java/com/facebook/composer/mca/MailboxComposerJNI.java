package com.facebook.composer.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxComposerJNI {
    static {
        C20050pB.loadLibrary("mailboxcomposerjni");
    }

    public static final native Object dispatchCqlOIJOOOOOZ(int i, int i2, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z);

    public static final native List getHeaderFields();
}
