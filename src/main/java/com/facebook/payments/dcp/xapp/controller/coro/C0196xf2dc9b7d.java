package com.facebook.payments.dcp.xapp.controller.coro;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C27r;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC30130E9q;
import p000X.MI9;

/* renamed from: com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro$getOrCreateQuote$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0196xf2dc9b7d extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ InterfaceC30130E9q $purchaseListener$inlined;
    public final /* synthetic */ QuoteControllerCoro this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0196xf2dc9b7d(C27r c27r, QuoteControllerCoro quoteControllerCoro, InterfaceC30130E9q interfaceC30130E9q) {
        super(c27r);
        this.this$0 = quoteControllerCoro;
        this.$purchaseListener$inlined = interfaceC30130E9q;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.this$0.A00.ATD("UNKNOWN_FAILURE");
        InterfaceC30130E9q interfaceC30130E9q = this.$purchaseListener$inlined;
        if (interfaceC30130E9q != null) {
            interfaceC30130E9q.CNP(MI9.A0S);
        }
    }
}
