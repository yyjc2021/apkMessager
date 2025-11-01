package com.facebook.privacy.e2ee.genericimpl.backup.common;

import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;

/* loaded from: classes9.dex */
public final class BackupNetworkEncodingUtils {
    public static final BackupNetworkEncodingUtils INSTANCE = new BackupNetworkEncodingUtils();

    public static final byte[] decodeFromBase64String(String str) {
        return AbstractC44810L6p.A1b(str, 8);
    }

    public static final String encodeToBase64String(byte[] bArr) {
        return AbstractC44811L6q.A0n(bArr, 8);
    }
}
