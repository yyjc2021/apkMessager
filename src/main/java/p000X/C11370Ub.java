package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", m489f = "Merge.kt", i = {}, m490l = {65}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Ub */
/* loaded from: classes.dex */
public final class C11370Ub extends C0NU implements Function2 {
    public final /* synthetic */ C0BA $collector;
    public final /* synthetic */ InterfaceC17500kW $inner;
    public final /* synthetic */ OXN $semaphore;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11370Ub(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW, C0BA c0ba, OXN oxn) {
        super(2, interfaceC09350Kg);
        this.$inner = interfaceC17500kW;
        this.$collector = c0ba;
        this.$semaphore = oxn;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C11370Ub(interfaceC09350Kg, this.$inner, this.$collector, this.$semaphore);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C11370Ub) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                InterfaceC17500kW interfaceC17500kW = this.$inner;
                C0BA c0ba = this.$collector;
                this.label = 1;
                if (interfaceC17500kW.collect(c0ba, this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            this.$semaphore.release();
            return C0Es.A00;
        } catch (Throwable th) {
            this.$semaphore.release();
            throw th;
        }
    }
}
