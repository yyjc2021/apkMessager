package com.facebook.analytics.diskmetrics;

import p000X.C20050pB;

/* loaded from: classes5.dex */
public final class FileHooks {
    public static final FileHooks INSTANCE = new FileHooks();

    static {
        C20050pB.loadLibrary("diskmetrics");
    }

    public static final native long[] dumpCurrentValues();

    public static final native String[] dumpKeys();

    public static final native void ensureInitialized();
}
