package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.8q4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8q4 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f428$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8q4(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f428$t = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C8q4(this.f428$t != 0 ? 1 : 0, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj2;
        if (this.f428$t != 0) {
            return ((C8q4) create(obj, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }
        if (interfaceC09350Kg != null) {
            interfaceC09350Kg.getContext();
        }
        C0Es c0Es = C0Es.A00;
        C0AX.A01(c0Es);
        return c0Es;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
