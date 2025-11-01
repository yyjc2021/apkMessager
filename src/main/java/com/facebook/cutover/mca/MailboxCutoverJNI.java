package com.facebook.cutover.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxCutoverJNI {
    static {
        C20050pB.loadLibrary("mailboxcutoverjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOJOOZ(int i, long j, Object obj, Object obj2, boolean z);

    public static final native Object dispatchCqlOJOZ(int i, long j, Object obj, boolean z);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
