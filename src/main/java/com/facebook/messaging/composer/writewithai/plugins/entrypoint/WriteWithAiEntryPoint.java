package com.facebook.messaging.composer.writewithai.plugins.entrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class WriteWithAiEntryPoint {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final EBB A05;
    public final ThreadKey A06;

    public WriteWithAiEntryPoint(Context context, C0X0 c0x0, FbUserSession fbUserSession, EBB ebb, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(c0x0, 4);
        C24750yX.A0G(ebb, 5);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A06 = threadKey;
        this.A01 = c0x0;
        this.A05 = ebb;
        this.A04 = C273518x.A00(68070);
        this.A03 = C273318u.A00(83266);
    }
}
