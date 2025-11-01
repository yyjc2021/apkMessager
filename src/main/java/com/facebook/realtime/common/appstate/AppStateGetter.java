package com.facebook.realtime.common.appstate;

import p000X.AnonymousClass467;
import p000X.C3TU;
import p000X.C4IO;
import p000X.C4KN;

/* loaded from: classes2.dex */
public class AppStateGetter implements C4IO, AnonymousClass467, C4KN {
    public final C4IO mAppForegroundStateGetter;
    public final AnonymousClass467 mAppNetworkStateGetter;
    public final C4KN mDataSaverStateGetter;

    public AppStateGetter(C4IO c4io, AnonymousClass467 anonymousClass467) {
        this(c4io, anonymousClass467, new C3TU());
    }

    @Override // p000X.C4KN
    public String dataSaverState() {
        return this.mDataSaverStateGetter.dataSaverState();
    }

    @Override // p000X.C4IO
    public boolean isAppForegrounded() {
        return this.mAppForegroundStateGetter.isAppForegrounded();
    }

    @Override // p000X.C4IO
    public boolean isAppSuspended() {
        return this.mAppForegroundStateGetter.isAppSuspended();
    }

    @Override // p000X.AnonymousClass467
    public boolean isNetworkConnected() {
        return this.mAppNetworkStateGetter.isNetworkConnected();
    }

    public AppStateGetter(C4IO c4io, AnonymousClass467 anonymousClass467, C4KN c4kn) {
        this.mAppForegroundStateGetter = c4io;
        this.mAppNetworkStateGetter = anonymousClass467;
        this.mDataSaverStateGetter = c4kn;
    }
}
