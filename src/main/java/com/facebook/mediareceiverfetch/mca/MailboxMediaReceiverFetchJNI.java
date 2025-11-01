package com.facebook.mediareceiverfetch.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxMediaReceiverFetchJNI {
    static {
        C20050pB.loadLibrary("mailboxmediareceiverfetchjni");
    }

    public static final native Object dispatchCqlOIIJOOOOOOOOO(int i, int i2, int i3, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9);

    public static final native Object dispatchCqlOIOOOO(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native Object dispatchCqlOJOOO(int i, long j, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchDasmOJOO(int i, long j, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
