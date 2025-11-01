package com.facebook.messaging.analytics.perf.classpreload;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C119705ke;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C9CI;
import p000X.InterfaceC90234Iy;

/* loaded from: classes5.dex */
public final class ChatHeadThreadViewClassPreloader extends C9CI {
    public final FbUserSession A00;
    public final C119705ke A01;
    public final C273418w A02;
    public final ExecutorService A03;

    public ChatHeadThreadViewClassPreloader() {
        C273418w c273418wA00 = C273518x.A00(67330);
        ExecutorService executorService = (ExecutorService) AbstractC272018e.A05(16420);
        this.A03 = executorService;
        this.A02 = AbstractC93754aD.A0Q(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(A00());
        this.A00 = fbUserSessionA06;
        c273418wA00.get();
        this.A01 = new C119705ke(executorService, C18N.A1X(C1CO.A0A(fbUserSessionA06), 36323062408302415L));
    }

    private final InterfaceC90234Iy A00() {
        return (InterfaceC90234Iy) C273418w.A0D(this.A02);
    }

    @Override // p000X.InterfaceC75563dG
    public void preloadClasses() {
    }
}
