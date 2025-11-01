package com.facebook.syncstates.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxSyncStatesJNI {
    static {
        C20050pB.loadLibrary("mailboxsyncstatesjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
