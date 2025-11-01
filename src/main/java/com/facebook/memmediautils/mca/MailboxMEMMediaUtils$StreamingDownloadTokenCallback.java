package com.facebook.memmediautils.mca;

import p000X.C24750yX;
import p000X.C51768P1n;
import p000X.RTM;

/* loaded from: classes10.dex */
public abstract class MailboxMEMMediaUtils$StreamingDownloadTokenCallback {
    private void callbackJNI(String str, String str2) {
        C51768P1n c51768P1n = (C51768P1n) this;
        C24750yX.A0G(str2, 1);
        c51768P1n.A01.execute(new RTM(c51768P1n.A00, str, str2));
    }
}
