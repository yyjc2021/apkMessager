package p000X;

/* renamed from: X.1nO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39381nO extends C47o {
    public int A00;
    public int A01;
    public C111185Jg A02;
    public C39381nO A03;
    public Object A04;
    public String A05;
    public final C39381nO A06;

    public C39381nO(C111185Jg c111185Jg, C39381nO c39381nO, int i, int i2, int i3, int i4) {
        this.A06 = c39381nO;
        this.A02 = c111185Jg;
        super.A02 = i2;
        this.A01 = i3;
        this.A00 = i4;
        super.A00 = -1;
        super.A01 = i;
    }

    @Override // p000X.C47o
    public /* bridge */ /* synthetic */ C47o A01() {
        return this.A06;
    }

    @Override // p000X.C47o
    public Object A02() {
        return this.A04;
    }

    @Override // p000X.C47o
    public String A03() {
        return this.A05;
    }

    @Override // p000X.C47o
    public void A05(Object obj) {
        this.A04 = obj;
    }

    public void A06(String str) throws C79393mV {
        this.A05 = str;
        C111185Jg c111185Jg = this.A02;
        if (c111185Jg == null || !c111185Jg.A00(str)) {
            return;
        }
        Object obj = c111185Jg.A03;
        throw new C79393mV(obj instanceof AbstractC78133k5 ? (AbstractC78133k5) obj : null, AbstractC10760Rg.A0k(AbstractC76793hO.A00(115), str, "'"));
    }
}
