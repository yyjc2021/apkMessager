package com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165607oQ;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes7.dex */
public final class ThreadSettingsNicknamesRow {
    public static final long A03 = AbstractC165607oQ.A06(ThreadSettingsNicknamesRow.class);
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;

    public final C35533Gtw A00() {
        if (this.A02 == null) {
            return null;
        }
        C273418w c273418wA00 = C273518x.A00(100075);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, 2132034433);
        gs9A00.A02 = FND.A2c;
        gs9A00.A00 = A03;
        GS9.A02(EnumC34141dR.A3X, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A7S, null, null);
        return C35533Gtw.A02(gs9A00, c273418wA00, this, 22);
    }
}
