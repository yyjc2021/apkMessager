package com.facebook.markinboxfolderseen.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxMarkInboxFolderSeenJNI {
    static {
        C20050pB.loadLibrary("mailboxmarkinboxfolderseenjni");
    }

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native Object dispatchOIOO(int i, int i2, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
