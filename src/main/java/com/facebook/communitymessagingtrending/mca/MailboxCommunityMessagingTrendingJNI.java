package com.facebook.communitymessagingtrending.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxCommunityMessagingTrendingJNI {
    static {
        C20050pB.loadLibrary("mailboxcommunitymessagingtrendingjni");
    }

    public static final native Object dispatchCqlOIIIOZZ(int i, int i2, int i3, int i4, Object obj, boolean z, boolean z2);

    public static final native Object dispatchCqlOIO(int i, int i2, Object obj);

    public static final native Object dispatchDasmOIIJJO(int i, int i2, int i3, long j, long j2, Object obj);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
