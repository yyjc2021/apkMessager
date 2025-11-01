package com.facebook.messaging.cutover.analytics.plugins.logging;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.InterfaceC1519378y;
import p000X.InterfaceC165037nE;

/* loaded from: classes5.dex */
public final class OpenThreadImpressionLogger {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC165037nE A02;
    public final InterfaceC1519378y A03;

    public OpenThreadImpressionLogger(Context context, FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE, InterfaceC1519378y interfaceC1519378y) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC165037nE, 2);
        C24750yX.A0G(interfaceC1519378y, 3);
        this.A00 = context;
        this.A02 = interfaceC165037nE;
        this.A03 = interfaceC1519378y;
        this.A01 = fbUserSession;
    }
}
