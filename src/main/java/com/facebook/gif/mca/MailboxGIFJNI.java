package com.facebook.gif.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxGIFJNI {
    static {
        C20050pB.loadLibrary("mailboxgifjni");
    }

    public static final native Object dispatchCqlOIIIJOOOOOOOO(int i, int i2, int i3, int i4, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8);

    public static final native Object dispatchCqlOIIOO(int i, int i2, int i3, Object obj, Object obj2);

    public static final native Object dispatchCqlOIOO(int i, int i2, Object obj, Object obj2);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchDasmOIIOO(int i, int i2, int i3, Object obj, Object obj2);

    public static final native Object dispatchDasmOIOOO(int i, int i2, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
