package com.facebook.msys.mci;

import p000X.C42151sz;

/* loaded from: classes2.dex */
public class SqlUtils {
    static {
        C42151sz.A00();
    }

    public static native void disableSqliteMemoryStatus();

    public static native void enableCustomAllocationTracker();

    public static native void enableSqliteMultiThreadAndroid();

    public static native void enableSqliteSmallMalloc();

    public static native boolean isMultiThreadEnabled();

    public static native void setSqliteMMAPSize(long j);
}
