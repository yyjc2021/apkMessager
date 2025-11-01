package com.facebook.professionalmode.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxProfessionalModeJNI {
    static {
        C20050pB.loadLibrary("mailboxprofessionalmodejni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchDasmOOZ(int i, Object obj, boolean z);

    public static final native List getHeaderFields();
}
