package com.facebook.locationsharing.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MailboxLocationSharingJNI {
    static {
        C20050pB.loadLibrary("mailboxlocationsharingjni");
    }

    public static final native Object dispatchCqlOJJJJJOO(int i, long j, long j2, long j3, long j4, long j5, Object obj, Object obj2);

    public static final native Object dispatchCqlOJJO(int i, long j, long j2, Object obj);

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native Object dispatchCqlOJOZ(int i, long j, Object obj, boolean z);

    public static final native Object dispatchDasmODDJJJJO(int i, double d, double d2, long j, long j2, long j3, long j4, Object obj);

    public static final native Object dispatchDasmODDJJO(int i, double d, double d2, long j, long j2, Object obj);

    public static final native Object dispatchDasmODDOO(int i, double d, double d2, Object obj, Object obj2);

    public static final native Object dispatchDasmOJO(int i, long j, Object obj);

    public static final native Object dispatchDasmOJOOOOO(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static final native List getHeaderFields();
}
