package p000X;

/* renamed from: X.4xL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105494xL extends C47o {
    public String A00;
    public Object A01;
    public final C83703uc A02;
    public final C47o A03;

    public C105494xL(C47o c47o, C39281nE c39281nE) {
        C83703uc c83703uc;
        super.A02 = c47o.A02;
        super.A00 = c47o.A00;
        this.A03 = c47o.A01();
        this.A00 = c47o.A03();
        this.A01 = c47o.A02();
        if (c47o instanceof C39381nO) {
            C39381nO c39381nO = (C39381nO) c47o;
            c83703uc = new C83703uc(c39281nE, c39381nO.A01, c39381nO.A00, -1L, -1L);
        } else {
            c83703uc = C83703uc.A01;
        }
        this.A02 = c83703uc;
    }

    @Override // p000X.C47o
    public C47o A01() {
        return this.A03;
    }

    @Override // p000X.C47o
    public Object A02() {
        return this.A01;
    }

    @Override // p000X.C47o
    public String A03() {
        return this.A00;
    }

    @Override // p000X.C47o
    public void A05(Object obj) {
        this.A01 = obj;
    }

    public C105494xL(C83703uc c83703uc, C47o c47o) {
        super.A02 = c47o.A02;
        super.A00 = c47o.A00;
        this.A03 = c47o.A01();
        this.A00 = c47o.A03();
        this.A01 = c47o.A02();
        this.A02 = c83703uc;
    }

    public C105494xL(C105494xL c105494xL, int i) {
        super.A02 = i;
        super.A00 = -1;
        this.A03 = c105494xL;
        this.A02 = c105494xL.A02;
    }

    public C105494xL() {
        super.A02 = 0;
        super.A00 = -1;
        this.A03 = null;
        this.A02 = C83703uc.A01;
    }
}
