package com.facebook.msys.mci;

import p000X.C42151sz;

/* loaded from: classes2.dex */
public class DatabaseFileManager {
    static {
        C42151sz.A00();
    }

    public static native boolean deleteDatabaseDirectoryNative(String str, int i, long j, boolean z);

    public static native boolean deleteDatabaseFilesForPathNative(String str);

    public static native boolean encryptAndDeleteDatabaseNative(long j, String str);
}
