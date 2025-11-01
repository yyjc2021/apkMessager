package p000X;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", m489f = "Transform.kt", i = {}, m490l = {UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0Z2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Z2 extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C271517y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Z2(C271517y c271517y, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = c271517y;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
