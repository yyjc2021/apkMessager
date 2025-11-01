package p000X;

/* loaded from: classes8.dex */
public final class HZF extends C0M7 {

    /* renamed from: $t */
    public final int f2156$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HZF(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2156$t = i;
        this.A04 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2156$t;
        this.A03 = obj;
        this.A00 |= Integer.MIN_VALUE;
        return i != 0 ? HZ8.A01(this, (HZ8) this.A04) : C42036JuI.A08(null, this, null, null, null, (C42036JuI) this.A04, 0);
    }
}
