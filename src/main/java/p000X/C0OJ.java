package p000X;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", m489f = "Transform.kt", i = {0, 0}, m490l = {UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP, 51}, m491m = "emit", n = {"value", "$this$onEach_u24lambda_u248"}, s = {"L$0", "L$1"})
/* renamed from: X.0OJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OJ extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C271617z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OJ(C271617z c271617z, InterfaceC09350Kg interfaceC09350Kg) {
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
