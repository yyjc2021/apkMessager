package com.facebook.messaging.threadsettings.plugins.threadviewentrypoint.implementation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C0M4;
import p000X.C134296Sd;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C60U;
import p000X.InterfaceC141096ir;

/* loaded from: classes5.dex */
public final class ThreadSettingsButtonImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C0M4 A02 = new C271818c(131187);
    public final C0M4 A03 = new C271918d(68264);
    public final ThreadKey A04;
    public final C60U A05;
    public final InterfaceC141096ir A06;
    public final C134296Sd A07;

    public ThreadSettingsButtonImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, InterfaceC141096ir interfaceC141096ir, C134296Sd c134296Sd) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A07 = c134296Sd;
        this.A06 = interfaceC141096ir;
        this.A04 = threadKey;
        this.A05 = c60u;
    }
}
