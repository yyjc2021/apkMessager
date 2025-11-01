package com.facebook.msys.mci;

import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import p000X.C42151sz;

/* loaded from: classes2.dex */
public class PrivacyContextCoding {
    public static final PrivacyContextCoding $redex_init_class = null;

    static {
        C42151sz.A00();
    }

    public static native PrivacyContext newPrivacyContextAllTransportNative(SqliteHolder sqliteHolder);

    public static native PrivacyContext newPrivacyContextNative(SqliteHolder sqliteHolder, String str, String str2);

    public static native PrivacyContext newPrivacyContextWithTransportKeyNative(SqliteHolder sqliteHolder, String str);
}
