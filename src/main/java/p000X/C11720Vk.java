package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", m489f = "SharingStarted.kt", i = {}, m490l = {154}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11720Vk extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C271617z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11720Vk(C271617z c271617z, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = c271617z;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(0, this);
    }
}
