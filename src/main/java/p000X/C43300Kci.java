package p000X;

/* renamed from: X.Kci */
/* loaded from: classes8.dex */
public final class C43300Kci extends C0M7 {

    /* renamed from: $t */
    public final int f2493$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43300Kci(InterfaceC09350Kg interfaceC09350Kg, C42036JuI c42036JuI, int i) {
        super(interfaceC09350Kg);
        this.f2493$t = i;
        this.A08 = c42036JuI;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2493$t;
        this.A07 = obj;
        this.A01 |= Integer.MIN_VALUE;
        C42036JuI c42036JuI = (C42036JuI) this.A08;
        switch (i) {
            case 0:
                return C42036JuI.A01(null, this, null, null, c42036JuI, null, 0);
            case 1:
                return C42036JuI.A02(null, this, null, null, c42036JuI, null, 0);
            default:
                return C42036JuI.A07(null, this, null, c42036JuI, 0);
        }
    }
}
