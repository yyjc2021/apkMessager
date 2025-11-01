package com.facebook.messaging.quickpromotion.plugins.threadlistmsys.threadlistbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C86253zw;
import p000X.InterfaceC88964Cw;

/* loaded from: classes2.dex */
public final class ThreadListQPMsysBannerImplementation {
    public C86253zw A00;
    public ListenableFuture A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final InterfaceC88964Cw A09;

    public ThreadListQPMsysBannerImplementation(Context context, FbUserSession fbUserSession, InterfaceC88964Cw interfaceC88964Cw) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(interfaceC88964Cw, 3);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A09 = interfaceC88964Cw;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 115545);
        this.A07 = C273518x.A00(16433);
        this.A08 = C273518x.A00(16421);
        this.A04 = C273518x.A00(147950);
        this.A06 = C273518x.A00(68587);
    }
}
