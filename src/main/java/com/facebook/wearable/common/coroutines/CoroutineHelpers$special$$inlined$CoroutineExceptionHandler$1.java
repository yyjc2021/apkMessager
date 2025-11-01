package com.facebook.wearable.common.coroutines;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C20270pY;
import p000X.C27r;
import p000X.C50888OgQ;
import p000X.InterfaceC09530Lf;

/* loaded from: classes9.dex */
public final class CoroutineHelpers$special$$inlined$CoroutineExceptionHandler$1 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public CoroutineHelpers$special$$inlined$CoroutineExceptionHandler$1(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        new C20270pY(new C50888OgQ(th, 48)).start();
    }
}
