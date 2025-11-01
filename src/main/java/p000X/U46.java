package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U46 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3483$t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final boolean A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U46(UCC ucc, SHU shu, Integer num, float f, float f2, float f3, int i, int i2, int i3, int i4, boolean z) {
        super(2);
        this.f3483$t = i4;
        this.A08 = shu;
        this.A07 = ucc;
        this.A02 = f;
        this.A00 = f2;
        this.A01 = f3;
        this.A05 = i;
        this.A06 = num;
        this.A09 = z;
        this.A03 = i2;
        this.A04 = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        SHU shu = (SHU) this.A08;
        UCC ucc = (UCC) this.A07;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i = this.A05;
        TNk.A01(interfaceC10960SgA0R, ucc, shu, (Integer) this.A06, f, f2, f3, i, AbstractC58458THb.A00(this.A03), this.A04, this.A09);
        return C0Es.A00;
    }
}
