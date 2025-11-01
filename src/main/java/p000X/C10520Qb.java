package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1", m489f = "Zip.kt", i = {}, m490l = {269}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10520Qb extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17500kW[] $flows;
    public final /* synthetic */ C08Q $transform$inlined;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C10520Qb(InterfaceC09350Kg interfaceC09350Kg, C08Q c08q, InterfaceC17500kW[] interfaceC17500kWArr) {
        super(2, interfaceC09350Kg);
        this.$flows = interfaceC17500kWArr;
        this.$transform$inlined = c08q;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C10520Qb c10520Qb = new C10520Qb(interfaceC09350Kg, this.$transform$inlined, this.$flows);
        c10520Qb.L$0 = obj;
        return c10520Qb;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C10520Qb) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            InterfaceC17500kW[] interfaceC17500kWArr = this.$flows;
            C0BD c0bd = C0BD.A00;
            C0Qc c0Qc = new C0Qc(null, this.$transform$inlined);
            this.label = 1;
            if (C0BF.A00(this, c0bd, c0Qc, interfaceC17470kT, interfaceC17500kWArr) == c0ay) {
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
