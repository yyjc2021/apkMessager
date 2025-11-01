package com.facebook.cuckoo.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxCuckooJNI {
    static {
        C20050pB.loadLibrary("mailboxcuckoojni");
    }

    public static final native Object dispatchCqlOIJOOOOO(int i, int i2, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native Object dispatchCqlOIO(int i, int i2, Object obj);

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native Object dispatchCqlOOZ(int i, Object obj, boolean z);

    public static final native Object dispatchDasmOIIOOOZ(int i, int i2, int i3, Object obj, Object obj2, Object obj3, boolean z);

    public static final native Object dispatchDasmOIO(int i, int i2, Object obj);

    public static final native Object dispatchDasmOIOOO(int i, int i2, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchDasmOO(int i, Object obj);

    public static final native Object dispatchDasmOOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native List getHeaderFields();
}
