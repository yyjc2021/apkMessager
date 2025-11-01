package com.oculus.coroutines;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC10760Rg;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* loaded from: classes8.dex */
public final class ScopeKt$Scope$$inlined$CoroutineExceptionHandler$1 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Function1 $additionalAction$inlined;
    public final /* synthetic */ String $subTag$inlined;
    public final /* synthetic */ String $tag$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScopeKt$Scope$$inlined$CoroutineExceptionHandler$1(C27r c27r, String str, String str2, Function1 function1) {
        super(c27r);
        this.$tag$inlined = str;
        this.$subTag$inlined = str2;
        this.$additionalAction$inlined = function1;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H(this.$tag$inlined, AbstractC10760Rg.A0Z("Uncaught exception: ", this.$subTag$inlined), th);
        this.$additionalAction$inlined.invoke(th);
    }
}
