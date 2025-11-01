package p000X;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m489f = "Combine.kt", i = {}, m490l = {28}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0BL */
/* loaded from: classes.dex */
public final class C0BL extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17500kW[] $flows;

    /* renamed from: $i */
    public final /* synthetic */ int f0$i;
    public final /* synthetic */ AtomicInteger $nonClosed;
    public final /* synthetic */ InterfaceC43091uq $resultChannel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BL(AtomicInteger atomicInteger, InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq, InterfaceC17500kW[] interfaceC17500kWArr, int i) {
        super(2, interfaceC09350Kg);
        this.$flows = interfaceC17500kWArr;
        this.f0$i = i;
        this.$nonClosed = atomicInteger;
        this.$resultChannel = interfaceC43091uq;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0BL(this.$nonClosed, interfaceC09350Kg, this.$resultChannel, this.$flows, this.f0$i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0BL) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        AtomicInteger atomicInteger;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                InterfaceC17500kW[] interfaceC17500kWArr = this.$flows;
                int i2 = this.f0$i;
                InterfaceC17500kW interfaceC17500kW = interfaceC17500kWArr[i2];
                C0BO c0bo = new C0BO(this.$resultChannel, i2);
                this.label = 1;
                if (interfaceC17500kW.collect(c0bo, this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.$resultChannel.AGG(null);
            }
            return C0Es.A00;
        } finally {
            if (this.$nonClosed.decrementAndGet() == 0) {
                this.$resultChannel.AGG(null);
            }
        }
    }
}
