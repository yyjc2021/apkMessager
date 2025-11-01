package com.facebook.profilesheet.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxProfileSheetJNI {
    static {
        C20050pB.loadLibrary("mailboxprofilesheetjni");
    }

    public static final native Object dispatchDasmOJJJO(int i, long j, long j2, long j3, Object obj);

    public static final native Object dispatchOJOO(int i, long j, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
