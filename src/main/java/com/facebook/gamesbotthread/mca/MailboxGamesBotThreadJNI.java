package com.facebook.gamesbotthread.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxGamesBotThreadJNI {
    static {
        C20050pB.loadLibrary("mailboxgamesbotthreadjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOIJO(int i, int i2, long j, Object obj);

    public static final native Object dispatchDasmOJJO(int i, long j, long j2, Object obj);

    public static final native List getHeaderFields();
}
