package com.facebook.ondevicenudity.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class MailboxOnDeviceNudityJNI {
    static {
        C20050pB.loadLibrary("mailboxondevicenudityjni");
    }

    public static final native Object dispatchCqlOIJOOOZ(int i, int i2, long j, Object obj, Object obj2, Object obj3, boolean z);

    public static final native Object dispatchCqlOIJOZ(int i, int i2, long j, Object obj, boolean z);

    public static final native Object dispatchDasmOIOOO(int i, int i2, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
