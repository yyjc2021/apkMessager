package com.facebook.threademoji.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxThreadEmojiJNI {
    static {
        C20050pB.loadLibrary("mailboxthreademojijni");
    }

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchCqlOOOZ(int i, Object obj, Object obj2, boolean z);

    public static final native List getHeaderFields();
}
