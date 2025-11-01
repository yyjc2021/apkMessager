package com.meta.compose.material3.bottomsheet;

import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AnonymousClass001;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C23950we;
import p000X.C36627Hac;
import p000X.InterfaceC09350Kg;
import p000X.JBB;
import p000X.U7F;

@DebugMetadata(m488c = "com.meta.compose.material3.bottomsheet.AnchoredDraggableKt$animateTo$2", m489f = "AnchoredDraggable.kt", i = {}, m490l = {680}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class AnchoredDraggableKt$animateTo$2 extends C0NU implements C08Q {
    public final /* synthetic */ AnchoredDraggableState $this_animateTo;
    public final /* synthetic */ float $velocity;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableKt$animateTo$2(AnchoredDraggableState anchoredDraggableState, InterfaceC09350Kg interfaceC09350Kg, float f) {
        super(4, interfaceC09350Kg);
        this.$this_animateTo = anchoredDraggableState;
        this.$velocity = f;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2 = new AnchoredDraggableKt$animateTo$2(this.$this_animateTo, (InterfaceC09350Kg) obj4, this.$velocity);
        anchoredDraggableKt$animateTo$2.L$0 = obj;
        anchoredDraggableKt$animateTo$2.L$1 = obj2;
        anchoredDraggableKt$animateTo$2.L$2 = obj3;
        return anchoredDraggableKt$animateTo$2.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            Object obj2 = this.L$0;
            float fA01 = ((JBB) this.L$1).A01(this.L$2);
            if (!Float.isNaN(fA01)) {
                C23950we c23950we = new C23950we();
                float fAp9 = Float.isNaN(this.$this_animateTo.A02.Ap9()) ? 0.0f : this.$this_animateTo.A02.Ap9();
                c23950we.element = fAp9;
                float f = this.$velocity;
                U7F u7f = (U7F) this.$this_animateTo.A0B.invoke();
                C36627Hac c36627Hac = new C36627Hac(15, obj2, c23950we);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (SuspendAnimationKt.A02(u7f, this, c36627Hac, fAp9, fA01, f) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
