package com.facebook.reachabilitysettings.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxReachabilitySettingsJNI {
    static {
        C20050pB.loadLibrary("mailboxreachabilitysettingsjni");
    }

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchCqlOOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchDasmOIIOOOOZ(int i, int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4, boolean z);

    public static final native Object dispatchDasmOIJOO(int i, int i2, long j, Object obj, Object obj2);

    public static final native Object dispatchDasmOOOOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7);

    public static final native List getHeaderFields();
}
