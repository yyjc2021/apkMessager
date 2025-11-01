package com.facebook.messenger.msys.filemanager.implementations;

import java.util.Arrays;
import p000X.C0M4;
import p000X.C1NP;
import p000X.C271818c;

/* loaded from: classes2.dex */
public final class DeviceEncryptionKeyProviderImpl {
    public static C1NP A01;
    public static byte[] A02;
    public final C0M4 A00 = new C271818c(16576);

    public static synchronized void A00(byte[] bArr) {
        byte[] bArrCopyOf;
        if (bArr == null) {
            byte[] bArr2 = A02;
            if (bArr2 != null) {
                Arrays.fill(bArr2, (byte) 0);
            }
            bArrCopyOf = null;
        } else {
            bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        }
        A02 = bArrCopyOf;
    }
}
