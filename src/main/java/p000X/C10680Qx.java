package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", m489f = "FlowCoroutine.kt", i = {}, m490l = {47}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10680Qx extends C0NU implements Function2 {
    public final /* synthetic */ Function3 $block;
    public final /* synthetic */ InterfaceC17470kT $this_flow;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10680Qx(InterfaceC09350Kg interfaceC09350Kg, Function3 function3, InterfaceC17470kT interfaceC17470kT) {
        super(2, interfaceC09350Kg);
        this.$block = function3;
        this.$this_flow = interfaceC17470kT;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C10680Qx c10680Qx = new C10680Qx(interfaceC09350Kg, this.$block, this.$this_flow);
        c10680Qx.L$0 = obj;
        return c10680Qx;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C10680Qx) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            Object obj2 = this.L$0;
            Function3 function3 = this.$block;
            InterfaceC17470kT interfaceC17470kT = this.$this_flow;
            this.label = 1;
            if (function3.invoke(obj2, interfaceC17470kT, this) == c0ay) {
                return c0ay;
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
