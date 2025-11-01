package com.facebook.messaging.msys.thread.writewithai.controller;

import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.msys.thread.writewithai.controller.WriteWithAiComposerController$fetchRewriteSuggestions$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes5.dex */
public final class C0155xec0908c5 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Function3 $onFailure$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0155xec0908c5(C27r c27r, Function3 function3) {
        super(c27r);
        this.$onFailure$inlined = function3;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("WriteWithAiComposerController", "uncaught exception during wwai generation", th);
        this.$onFailure$inlined.invoke(null, null, null);
    }
}
