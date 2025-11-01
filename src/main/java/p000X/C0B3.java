package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", m489f = "Merge.kt", i = {}, m490l = {213, 213}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0B3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0B3 extends C0NU implements Function3 {
    public final /* synthetic */ Function2 $transform;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B3(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        super(3, interfaceC09350Kg);
        this.$transform = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C0B3 c0b3 = new C0B3((InterfaceC09350Kg) obj3, this.$transform);
        c0b3.L$0 = obj;
        c0b3.L$1 = obj2;
        return c0b3.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        InterfaceC17470kT interfaceC17470kT;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            Object obj2 = this.L$1;
            Function2 function2 = this.$transform;
            this.L$0 = interfaceC17470kT;
            this.label = 1;
            obj = function2.invoke(obj2, this);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                return C0Es.A00;
            }
            interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
        }
        this.L$0 = null;
        this.label = 2;
        if (interfaceC17470kT.emit(obj, this) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
