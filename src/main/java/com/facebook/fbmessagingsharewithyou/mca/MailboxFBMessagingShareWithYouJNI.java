package com.facebook.fbmessagingsharewithyou.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxFBMessagingShareWithYouJNI {
    static {
        C20050pB.loadLibrary("mailboxfbmessagingsharewithyoujni");
    }

    public static final native Object dispatchCqlOIJOOZZZ(int i, int i2, long j, Object obj, Object obj2, boolean z, boolean z2, boolean z3);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchCqlOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native List getHeaderFields();
}
