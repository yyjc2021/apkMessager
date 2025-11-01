package com.google.android.play.core.install;

import p000X.InterfaceC76053eQ;

/* loaded from: classes2.dex */
public final class NativeInstallStateUpdateListener implements InterfaceC76053eQ {
    @Override // p000X.InterfaceC76053eQ
    public final /* bridge */ /* synthetic */ void CWN(Object obj) {
        onStateUpdate(null);
    }

    public native void onStateUpdate(InstallState installState);
}
