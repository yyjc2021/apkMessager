package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3l */
/* loaded from: classes11.dex */
public final class C59999U3l extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3475$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59999U3l(int i, int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        super(2);
        this.f3475$t = i3;
        this.A04 = obj;
        this.A03 = obj2;
        this.A05 = obj3;
        this.A02 = obj4;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f3475$t;
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        Object obj3 = this.A04;
        switch (i) {
            case 0:
                UCC ucc = (UCC) this.A03;
                C53292Zf c53292Zf = (C53292Zf) this.A05;
                AbstractC57481SoE.A00(interfaceC10960SgA0R, ucc, (SHT) this.A02, (InterfaceC60066U6b) obj3, c53292Zf, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            case 1:
                C53292Zf c53292Zf2 = (C53292Zf) this.A05;
                SHT sht = (SHT) this.A02;
                AbstractC58551TNn.A00(interfaceC10960SgA0R, (UCC) this.A03, sht, (InterfaceC60066U6b) obj3, c53292Zf2, AbstractC58458THb.A00(this.A00), this.A01);
                break;
            default:
                UCC ucc2 = (UCC) this.A03;
                InterfaceC60070U6f interfaceC60070U6f = (InterfaceC60070U6f) this.A05;
                AbstractC58559TSd.A01(interfaceC10960SgA0R, ucc2, (InterfaceC60068U6d) this.A02, (InterfaceC60069U6e) obj3, interfaceC60070U6f, AbstractC58458THb.A00(this.A00), this.A01);
                break;
        }
        return C0Es.A00;
    }
}
