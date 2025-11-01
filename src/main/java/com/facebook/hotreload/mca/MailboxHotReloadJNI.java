package com.facebook.hotreload.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxHotReloadJNI {
    static {
        C20050pB.loadLibrary("mailboxhotreloadjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native void dispatchVOZ(int i, Object obj, boolean z);

    public static final native List getHeaderFields();
}
