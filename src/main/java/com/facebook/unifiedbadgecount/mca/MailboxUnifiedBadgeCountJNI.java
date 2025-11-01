package com.facebook.unifiedbadgecount.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxUnifiedBadgeCountJNI {
    static {
        C20050pB.loadLibrary("mailboxunifiedbadgecountjni");
    }

    public static final native Object dispatchCqlOIO(int i, int i2, Object obj);

    public static final native Object dispatchCqlOIOOZ(int i, int i2, Object obj, Object obj2, boolean z);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
