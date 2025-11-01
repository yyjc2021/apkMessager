package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class HZC extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2154$t;
    public boolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HZC(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2154$t = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        HZC hzc = new HZC(AbstractC22358AkJ.A1Z(this.f2154$t) ? 1 : 0, interfaceC09350Kg);
        hzc.A00 = AnonymousClass001.A1U(obj);
        return hzc;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((HZC) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        return Boolean.valueOf(this.A00);
    }
}
