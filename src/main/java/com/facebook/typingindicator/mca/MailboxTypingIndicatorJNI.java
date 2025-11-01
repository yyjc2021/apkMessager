package com.facebook.typingindicator.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxTypingIndicatorJNI {
    static {
        C20050pB.loadLibrary("mailboxtypingindicatorjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOOOZZ(int i, Object obj, Object obj2, Object obj3, boolean z, boolean z2);

    public static final native List getHeaderFields();
}
