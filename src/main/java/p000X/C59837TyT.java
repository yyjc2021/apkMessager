package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.TyT */
/* loaded from: classes11.dex */
public final class C59837TyT implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3450$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C59837TyT(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        this.f3450$t = i3;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A04 = obj3;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        if (this.f3450$t != 0) {
            InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
            AbstractC57365Sm5.A00((C59765TxH) this.A03, interfaceC10960Sg, this.A02, (Function2) this.A04, this.A00, AbstractC58458THb.A00(this.A01));
        } else {
            InterfaceC10960Sg interfaceC10960Sg2 = (InterfaceC10960Sg) obj;
            AbstractC57363Sm3.A00((UA5) this.A02, interfaceC10960Sg2, this.A03, this.A04, this.A00, AbstractC58458THb.A00(this.A01));
        }
        return C0Es.A00;
    }
}
