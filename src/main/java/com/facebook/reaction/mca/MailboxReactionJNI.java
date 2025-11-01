package com.facebook.reaction.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxReactionJNI {
    static {
        C20050pB.loadLibrary("mailboxreactionjni");
    }

    public static final native Object dispatchCqlOIO(int i, int i2, Object obj);

    public static final native Object dispatchDasmOJJJOOOO(int i, long j, long j2, long j3, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native List getHeaderFields();
}
