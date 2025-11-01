package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dl0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29010Dl0 extends C0NU implements Function1 {

    /* renamed from: $t */
    public final int f1430$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29010Dl0(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(1, interfaceC09350Kg);
        this.f1430$t = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        return new C29010Dl0(AbstractC22358AkJ.A1Z(this.f1430$t) ? 1 : 0, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        create((InterfaceC09350Kg) obj);
        C0AX.A01(C0Es.A00);
        return C18N.A0g();
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AX.A01(obj);
        return C18N.A0g();
    }
}
