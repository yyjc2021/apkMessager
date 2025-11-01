package com.facebook.messaging.analytics.perf.classpreload;

import java.util.concurrent.ExecutorService;
import p000X.AbstractC272018e;
import p000X.C119705ke;
import p000X.C9CI;

/* loaded from: classes5.dex */
public final class AccountSwitchClassPreloader extends C9CI {
    public final C119705ke A00;
    public final ExecutorService A01;

    public AccountSwitchClassPreloader() {
        ExecutorService executorService = (ExecutorService) AbstractC272018e.A05(16420);
        this.A01 = executorService;
        this.A00 = new C119705ke(executorService, true);
    }

    public final void A00() {
        this.A00.A00(this);
    }

    @Override // p000X.InterfaceC75563dG
    public void preloadClasses() {
    }
}
