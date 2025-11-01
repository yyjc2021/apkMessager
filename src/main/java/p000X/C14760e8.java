package p000X;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2", m489f = "Merge.kt", i = {}, m490l = {UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP, UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0e8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14760e8 extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C271617z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14760e8(C271617z c271617z, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = c271617z;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
