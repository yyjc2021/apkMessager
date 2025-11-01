package com.facebook.searchaibots.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxSearchAiBotsJNI {
    static {
        C20050pB.loadLibrary("mailboxsearchaibotsjni");
    }

    public static final native Object dispatchCqlOIO(int i, int i2, Object obj);

    public static final native Object dispatchDasmOIOO(int i, int i2, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
