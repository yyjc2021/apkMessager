package com.facebook.messaging.contactstab.loader;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C27r;
import p000X.C30222EDt;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.contactstab.loader.ContactsTabActiveNowLoaderCoordinator$maybeFetchNotes$runnable$1$run$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes7.dex */
public final class C0137x397ae66c extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C30222EDt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0137x397ae66c(C27r c27r, C30222EDt c30222EDt) {
        super(c27r);
        this.this$0 = c30222EDt;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.this$0.A0F.CCL();
    }
}
