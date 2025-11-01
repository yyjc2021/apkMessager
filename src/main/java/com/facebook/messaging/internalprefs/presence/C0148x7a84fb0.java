package com.facebook.messaging.internalprefs.presence;

import com.facebook.litho.LithoView;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AbstractC44921yC;
import p000X.B4K;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.internalprefs.presence.PresenceDebugDialogFragment$updateView$lambda$2$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0148x7a84fb0 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ LithoView $view$inlined;
    public final /* synthetic */ B4K this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0148x7a84fb0(C27r c27r, B4K b4k, LithoView lithoView) {
        super(c27r);
        this.this$0 = b4k;
        this.$view$inlined = lithoView;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        AbstractC44921yC.A00(this.$view$inlined).Coh(B4K.__redex_internal_original_name);
    }
}
