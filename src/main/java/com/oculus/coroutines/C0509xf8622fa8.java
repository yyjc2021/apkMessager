package com.oculus.coroutines;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C0AX;
import p000X.C27r;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;

/* renamed from: com.oculus.coroutines.ContinuationScopeKt$ContinuationScope$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0509xf8622fa8 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ InterfaceC09350Kg $continuation$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0509xf8622fa8(C27r c27r, InterfaceC09350Kg interfaceC09350Kg) {
        super(c27r);
        this.$continuation$inlined = interfaceC09350Kg;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.$continuation$inlined.resumeWith(C0AX.A00(th));
    }
}
