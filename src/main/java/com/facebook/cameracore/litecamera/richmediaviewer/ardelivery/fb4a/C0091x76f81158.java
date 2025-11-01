package com.facebook.cameracore.litecamera.richmediaviewer.ardelivery.fb4a;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C27r;
import p000X.E9D;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.cameracore.litecamera.richmediaviewer.ardelivery.fb4a.AvatarEffectApplier$load$lambda$1$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0091x76f81158 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ E9D $callback$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0091x76f81158(C27r c27r, E9D e9d) {
        super(c27r);
        this.$callback$inlined = e9d;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.$callback$inlined.onFailure(new Exception(th));
    }
}
