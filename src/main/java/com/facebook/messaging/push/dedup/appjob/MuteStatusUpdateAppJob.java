package com.facebook.messaging.push.dedup.appjob;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC272018e;
import p000X.C19p;
import p000X.C1Ae;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40321pS;
import p000X.C40331pT;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class MuteStatusUpdateAppJob {
    public final Context A00;
    public final InterfaceC17960lN A01;
    public final C273418w A02;
    public final C40321pS A03;
    public final C40331pT A04;
    public final boolean A05;
    public final FbUserSession A06;
    public final C1Ae A07;

    public MuteStatusUpdateAppJob(C1Ae c1Ae) {
        this.A07 = c1Ae;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = (InterfaceC17960lN) C272118f.A01(131160);
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A03 = (C40321pS) AbstractC272018e.A09(interfaceC76673fl, 16689);
        this.A04 = (C40331pT) AbstractC272018e.A09(interfaceC76673fl, 67053);
        this.A02 = C273518x.A00(16437);
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A05 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322770350525808L);
    }
}
