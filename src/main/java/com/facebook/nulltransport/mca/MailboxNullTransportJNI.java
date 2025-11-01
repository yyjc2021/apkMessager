package com.facebook.nulltransport.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxNullTransportJNI {
    static {
        C20050pB.loadLibrary("mailboxnulltransportjni");
    }

    public static final native Object dispatchCqlOJOOO(int i, long j, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
