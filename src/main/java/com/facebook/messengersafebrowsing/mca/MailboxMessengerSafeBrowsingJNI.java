package com.facebook.messengersafebrowsing.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxMessengerSafeBrowsingJNI {
    static {
        C20050pB.loadLibrary("mailboxmessengersafebrowsingjni");
    }

    public static final native Object dispatchCqlOIJOO(int i, int i2, long j, Object obj, Object obj2);

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOJOO(int i, long j, Object obj, Object obj2);

    public static final native Object dispatchCqlOJOOZ(int i, long j, Object obj, Object obj2, boolean z);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native Object dispatchCqlOOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native Object dispatchCqlOOOOO(int i, Object obj, Object obj2, Object obj3, Object obj4);

    public static final native List getHeaderFields();
}
