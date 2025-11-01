package com.facebook.filteredthreadsranges.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxFilteredThreadsRangesJNI {
    static {
        C20050pB.loadLibrary("mailboxfilteredthreadsrangesjni");
    }

    public static final native Object dispatchCqlOIJO(int i, int i2, long j, Object obj);

    public static final native Object dispatchDasmOIJOOO(int i, int i2, long j, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchDasmOIJOOOOOOOOOOZZ(int i, int i2, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, boolean z, boolean z2);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
