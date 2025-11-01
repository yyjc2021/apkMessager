package com.facebook.crypto.module;

import java.util.Arrays;
import p000X.C46C;

/* loaded from: classes2.dex */
public class SecureMessageDEKConfigureSetter implements C46C {
    public static SecureMessageDEKConfigureSetter A00;
    public static byte[] A01;

    @Override // p000X.C46C
    public void D0U(byte[] bArr) {
        A01 = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
    }

    @Override // p000X.C46C
    public synchronized void DHB() {
        byte[] bArr = A01;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
        A01 = null;
    }
}
