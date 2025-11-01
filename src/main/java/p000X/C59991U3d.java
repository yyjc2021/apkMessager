package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3d */
/* loaded from: classes11.dex */
public final class C59991U3d extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3473$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59991U3d(Object obj, int i, Object obj2, int i2, int i3) {
        super(2);
        this.f3473$t = i3;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f3473$t;
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        switch (i) {
            case 0:
                AbstractC58550TNm.A00(interfaceC10960SgA0R, (UCC) this.A03, (CAX) this.A02, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 1:
                AbstractC58550TNm.A01(interfaceC10960SgA0R, (UCC) this.A03, (CAZ) this.A02, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 2:
                AbstractC58550TNm.A02(interfaceC10960SgA0R, (UCC) this.A03, (AbstractC26053CPw) this.A02, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 3:
                AbstractC58558TSc.A03(interfaceC10960SgA0R, (UCC) this.A03, (InterfaceC60068U6d) this.A02, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 4:
                AbstractC58558TSc.A00(interfaceC10960SgA0R, (UCC) this.A03, (C56555SHm) this.A02, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 5:
                AbstractC58558TSc.A01(interfaceC10960SgA0R, (UCC) this.A03, (C56553SHk) this.A02, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 6:
                AbstractC58558TSc.A02(interfaceC10960SgA0R, (UCC) this.A03, (C56554SHl) this.A02, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 7:
                TI1.A01(interfaceC10960SgA0R, (UCC) this.A02, (InterfaceC60069U6e) this.A03, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 8:
                TI1.A00(interfaceC10960SgA0R, (UCC) this.A02, (C56556SHn) this.A03, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 9:
                TI2.A00(interfaceC10960SgA0R, (UCC) this.A02, (C56557SHo) this.A03, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            default:
                TI2.A01(interfaceC10960SgA0R, (UCC) this.A02, (InterfaceC60070U6f) this.A03, AbstractC58458THb.A00(this.A00), this.A01);
                break;
        }
        return C0Es.A00;
    }
}
