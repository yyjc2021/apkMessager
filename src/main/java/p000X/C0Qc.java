package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$1", m489f = "Zip.kt", i = {}, m490l = {270}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Qc, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Qc extends C0NU implements Function3 {
    public final /* synthetic */ C08Q $transform$inlined;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C0Qc(InterfaceC09350Kg interfaceC09350Kg, C08Q c08q) {
        super(3, interfaceC09350Kg);
        this.$transform$inlined = c08q;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C0Qc c0Qc = new C0Qc((InterfaceC09350Kg) obj3, this.$transform$inlined);
        c0Qc.L$0 = obj;
        c0Qc.L$1 = obj2;
        return c0Qc.invokeSuspend(C0Es.A00);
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
            Object[] objArr = (Object[]) this.L$1;
            C08Q c08q = this.$transform$inlined;
            Object obj3 = objArr[0];
            Object obj4 = objArr[1];
            this.label = 1;
            if (c08q.invoke(obj2, obj3, obj4, this) == c0ay) {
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
