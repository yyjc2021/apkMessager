package com.facebook.sticker.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxStickerJNI {
    static {
        C20050pB.loadLibrary("mailboxstickerjni");
    }

    public static final native Object dispatchCqlOJJOOO(int i, long j, long j2, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOJOOZZ(int i, long j, Object obj, Object obj2, boolean z, boolean z2);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchCqlOOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchCqlOOOZ(int i, Object obj, Object obj2, boolean z);

    public static final native Object dispatchDasmODIIIOOOOOOOOZZZ(int i, double d, int i2, int i3, int i4, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, boolean z, boolean z2, boolean z3);

    public static final native Object dispatchDasmODIIJOOO(int i, double d, int i2, int i3, long j, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native Object dispatchOOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
