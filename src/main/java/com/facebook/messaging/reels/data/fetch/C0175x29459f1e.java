package com.facebook.messaging.reels.data.fetch;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC22356AkH;
import p000X.AbstractC24390xg;
import p000X.C18N;
import p000X.C27846D9n;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.reels.data.fetch.MessengerReelsViewerDataProviderImpl$fetchInitialReelFromOpen$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0175x29459f1e extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C27846D9n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0175x29459f1e(C27r c27r, C27846D9n c27846D9n) {
        super(c27r);
        this.this$0 = c27846D9n;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        AbstractC22356AkH.A1U(this.this$0.A02, C18N.A0g());
    }
}
