package com.facebook.messaging.analytics.perf.classpreload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC272018e;
import p000X.C119705ke;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C9CI;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class MsysThreadViewClassPreloader extends C9CI {
    public final FbUserSession A00;
    public final C119705ke A01;
    public final C273418w A02;
    public final ExecutorService A03;

    public MsysThreadViewClassPreloader() {
        C273418w c273418wA00 = C273518x.A00(67330);
        ExecutorService executorService = (ExecutorService) AbstractC272018e.A05(16420);
        this.A03 = executorService;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06(A00());
        c273418wA00.get();
        this.A01 = new C119705ke(executorService, true);
    }

    private final InterfaceC90234Iy A00() {
        return (InterfaceC90234Iy) this.A02.A00.get();
    }

    public final void A01() {
        this.A01.A00(this);
    }

    @Override // p000X.InterfaceC75563dG
    public void preloadClasses() {
    }
}
