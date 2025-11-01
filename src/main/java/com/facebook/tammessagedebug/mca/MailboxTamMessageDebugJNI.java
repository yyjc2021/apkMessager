package com.facebook.tammessagedebug.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxTamMessageDebugJNI {
    static {
        C20050pB.loadLibrary("mailboxtammessagedebugjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOOOZ(int i, Object obj, Object obj2, boolean z);

    public static final native List getHeaderFields();
}
