package p000X;

import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt", m489f = "CompletableFutureExtensions.kt", i = {}, m490l = {21}, m491m = "awaitNotNull", n = {}, s = {})
/* renamed from: X.5L5 */
/* loaded from: classes4.dex */
public final class C5L5 extends C0M7 {
    public int label;
    public /* synthetic */ Object result;

    public C5L5(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CompletableFutureExtensionsKt.A01(null, this);
    }
}
