package com.facebook.familycentersupervision.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxFamilyCenterSupervisionJNI {
    static {
        C20050pB.loadLibrary("mailboxfamilycentersupervisionjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchDasmOJJOO(int i, long j, long j2, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
