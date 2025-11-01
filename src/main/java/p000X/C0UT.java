package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m489f = "ChannelFlow.kt", i = {}, m490l = {148}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0UT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UT extends C0NU implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbstractC09140Jd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C0UT(InterfaceC09350Kg interfaceC09350Kg, AbstractC09140Jd abstractC09140Jd) {
        super(2, interfaceC09350Kg);
        this.this$0 = abstractC09140Jd;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0UT c0ut = new C0UT(interfaceC09350Kg, this.this$0);
        c0ut.L$0 = obj;
        return c0ut;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0UT) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            AbstractC09140Jd abstractC09140Jd = this.this$0;
            this.label = 1;
            if (abstractC09140Jd.A0A(interfaceC17470kT, this) == c0ay) {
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
