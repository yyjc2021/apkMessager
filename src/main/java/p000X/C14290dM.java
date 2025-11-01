package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$1$1", m489f = "Merge.kt", i = {}, m490l = {79}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14290dM extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C271517y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14290dM(C271517y c271517y, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = c271517y;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(this, null);
    }
}
