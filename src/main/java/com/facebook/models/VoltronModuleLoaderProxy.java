package com.facebook.models;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import p000X.C18N;
import p000X.InterfaceC163797l3;

/* loaded from: classes4.dex */
public class VoltronModuleLoaderProxy {
    public final InterfaceC163797l3 mVoltronModuleLoader;

    public VoltronModuleLoaderProxy(InterfaceC163797l3 interfaceC163797l3) {
        this.mVoltronModuleLoader = interfaceC163797l3;
    }

    public ListenableFuture loadModule() {
        InterfaceC163797l3 interfaceC163797l3 = this.mVoltronModuleLoader;
        if (interfaceC163797l3 != null) {
            return interfaceC163797l3.loadModule();
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        settableFutureA0f.set(new VoltronLoadingResult(true, true));
        return settableFutureA0f;
    }

    public boolean requireLoad() {
        InterfaceC163797l3 interfaceC163797l3 = this.mVoltronModuleLoader;
        if (interfaceC163797l3 == null) {
            return false;
        }
        return interfaceC163797l3.requireLoad();
    }
}
