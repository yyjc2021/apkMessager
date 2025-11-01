package com.facebook.parentthreadutil.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxParentThreadUtilJNI {
    static {
        C20050pB.loadLibrary("mailboxparentthreadutiljni");
    }

    public static final native Object dispatchCqlOIOZ(int i, int i2, Object obj, boolean z);

    public static final native List getHeaderFields();
}
