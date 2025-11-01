package com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.entrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C60U;
import p000X.C94H;
import p000X.S2B;

/* loaded from: classes5.dex */
public final class TASEntrypointButton {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final ThreadViewColorScheme A07;
    public final S2B A08;
    public final C60U A09;

    public TASEntrypointButton(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        C24750yX.A0G(c0x0, 3);
        C24750yX.A0G(threadViewColorScheme, 4);
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A07 = threadViewColorScheme;
        this.A09 = c60u;
        this.A06 = threadKey;
        this.A05 = C273518x.A00(16710);
        this.A04 = C273318u.A00(68084);
        this.A03 = C273318u.A00(68085);
        this.A08 = new C94H(this, 3);
    }
}
