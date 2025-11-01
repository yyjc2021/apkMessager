package com.facebook.memmediautils.mca;

import p000X.C24750yX;
import p000X.P1l;
import p000X.RunnableC54983RVq;

/* loaded from: classes10.dex */
public abstract class MailboxMEMMediaUtils$BytesAvailableHandlerCallback {
    private void callbackJNI(String str, byte[] bArr, long j, long j2, long j3, boolean z) {
        P1l p1l = (P1l) this;
        C24750yX.A0I(str, bArr);
        p1l.A01.execute(new RunnableC54983RVq(p1l.A00, str, bArr, j, j2, j3, z));
    }
}
