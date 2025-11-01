package com.facebook.messaging.activation.datafetch;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AbstractC47501MjA;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.activation.datafetch.FriendingPostMrBannerQueryUtil$executeQuery$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes9.dex */
public final class C0107x1100c485 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0107x1100c485(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        AbstractC47501MjA.A00.set(false);
        C18960nH.A0H("FriendingPostMrBannerQueryUtil", "Exception has occurred: ", th);
    }
}
