package com.facebook.profiledirectory.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxProfileDirectoryJNI {
    static {
        C20050pB.loadLibrary("mailboxprofiledirectoryjni");
    }

    public static final native Object dispatchDasmOJOOOOOOO(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7);

    public static final native List getHeaderFields();
}
