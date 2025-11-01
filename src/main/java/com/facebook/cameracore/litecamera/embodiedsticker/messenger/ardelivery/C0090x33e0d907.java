package com.facebook.cameracore.litecamera.embodiedsticker.messenger.ardelivery;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C27r;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC55530Rjv;

/* renamed from: com.facebook.cameracore.litecamera.embodiedsticker.messenger.ardelivery.MessengerAvatarEffectFetcher$fetch$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0090x33e0d907 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ InterfaceC55530Rjv $callback$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0090x33e0d907(C27r c27r, InterfaceC55530Rjv interfaceC55530Rjv) {
        super(c27r);
        this.$callback$inlined = interfaceC55530Rjv;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        new Exception(th);
    }
}
