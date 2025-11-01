package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.U0g, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59927U0g extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f3465$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59927U0g(int i) {
        super(3, null);
        this.f3465$t = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        if (1 - this.f3465$t == 0) {
            ((Number) obj2).floatValue();
        }
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj3;
        if (interfaceC09350Kg != null) {
            interfaceC09350Kg.getContext();
        }
        C0Es c0Es = C0Es.A00;
        C0AX.A01(c0Es);
        return c0Es;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AX.A01(obj);
        return C0Es.A00;
    }
}
