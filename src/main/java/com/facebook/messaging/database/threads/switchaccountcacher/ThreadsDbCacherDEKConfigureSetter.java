package com.facebook.messaging.database.threads.switchaccountcacher;

import p000X.AbstractC44814L6t;
import p000X.C46C;
import p000X.C48453N5t;

/* loaded from: classes9.dex */
public final class ThreadsDbCacherDEKConfigureSetter implements C46C {
    public static ThreadsDbCacherDEKConfigureSetter A00;
    public static final C48453N5t A02 = new C48453N5t();
    public static byte[] A01 = new byte[0];

    @Override // p000X.C46C
    public synchronized void D0U(byte[] bArr) {
        C48453N5t.A00(A02);
        if (bArr != null) {
            A01 = AbstractC44814L6t.A1a(bArr);
        }
    }

    @Override // p000X.C46C
    public synchronized void DHB() {
        C48453N5t.A00(A02);
    }
}
