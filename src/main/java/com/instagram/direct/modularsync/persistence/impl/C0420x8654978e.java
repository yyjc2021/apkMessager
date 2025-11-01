package com.instagram.direct.modularsync.persistence.impl;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AnonymousClass001;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV2Impl$special$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes7.dex */
public final class C0420x8654978e extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ MDCoreAuthoritativeStoreV2Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0420x8654978e(C27r c27r, MDCoreAuthoritativeStoreV2Impl mDCoreAuthoritativeStoreV2Impl) {
        super(c27r);
        this.this$0 = mDCoreAuthoritativeStoreV2Impl;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        throw AnonymousClass001.A0R("debugLogger");
    }
}
