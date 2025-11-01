package com.facebook.spectra.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxSpectraJNI {
    static {
        C20050pB.loadLibrary("mailboxspectrajni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchOJOO(int i, long j, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
