package com.facebook.msys.mcs;

import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import p000X.C1TH;

@Deprecated
/* loaded from: classes2.dex */
public class Messaging {
    static {
        C1TH.A00();
    }

    public static native boolean setContactSyncParamsNative(SqliteHolder sqliteHolder, Integer num, Integer num2);

    public static native boolean setMailboxSyncParamsNative(SqliteHolder sqliteHolder, Integer num, Integer num2, Integer num3, Integer num4, Float f, Integer num5, Integer num6, String str, String str2, Integer num7, String str3);
}
