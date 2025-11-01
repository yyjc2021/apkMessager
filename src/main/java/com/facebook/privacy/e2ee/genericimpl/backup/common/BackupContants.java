package com.facebook.privacy.e2ee.genericimpl.backup.common;

import java.nio.charset.Charset;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class BackupContants {
    public static final byte[] DEFAULT_PASSWORD;
    public static final BackupContants INSTANCE = new BackupContants();

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        byte[] bytes = "0000".getBytes(charsetForName);
        C24750yX.A0C(bytes);
        DEFAULT_PASSWORD = bytes;
    }

    public static final byte[] getDEFAULT_PASSWORD() {
        return DEFAULT_PASSWORD;
    }
}
