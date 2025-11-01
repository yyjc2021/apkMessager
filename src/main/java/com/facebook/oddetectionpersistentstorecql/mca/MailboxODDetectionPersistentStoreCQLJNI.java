package com.facebook.oddetectionpersistentstorecql.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MailboxODDetectionPersistentStoreCQLJNI {
    static {
        C20050pB.loadLibrary("mailboxoddetectionpersistentstorecqljni");
    }

    public static final native Object dispatchCqlODJJOZ(int i, double d, long j, long j2, Object obj, boolean z);

    public static final native Object dispatchCqlOJJO(int i, long j, long j2, Object obj);

    public static final native Object dispatchCqlOJJOZ(int i, long j, long j2, Object obj, boolean z);

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOJOOOOOOO(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7);

    public static final native Object dispatchCqlOJOZ(int i, long j, Object obj, boolean z);

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
