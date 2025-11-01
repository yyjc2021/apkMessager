package p000X;

/* renamed from: X.P7l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51870P7l extends C47o {
    public long A00;
    public C111185Jg A01;
    public Object A02;
    public boolean A03;
    public C51870P7l A04;
    public String A05;
    public final C51870P7l A06;

    public C51870P7l(C111185Jg c111185Jg, C51870P7l c51870P7l, Object obj, int i) {
        super.A02 = i;
        this.A06 = c51870P7l;
        super.A01 = c51870P7l == null ? 0 : ((C47o) c51870P7l).A01 + 1;
        this.A01 = c111185Jg;
        super.A00 = -1;
        this.A02 = obj;
    }

    @Override // p000X.C47o
    public /* bridge */ /* synthetic */ C47o A01() {
        return this.A06;
    }

    @Override // p000X.C47o
    public Object A02() {
        return this.A02;
    }

    @Override // p000X.C47o
    public final String A03() {
        if (!this.A03) {
            return null;
        }
        String str = this.A05;
        return str == null ? String.valueOf(this.A00) : str;
    }

    @Override // p000X.C47o
    public void A05(Object obj) {
        this.A02 = obj;
    }

    public C51870P7l A06(Object obj) {
        C51870P7l c51870P7l = this.A04;
        if (c51870P7l == null) {
            C111185Jg c111185Jg = this.A01;
            C51870P7l c51870P7l2 = new C51870P7l(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), this, obj, 1);
            this.A04 = c51870P7l2;
            return c51870P7l2;
        }
        ((C47o) c51870P7l).A02 = 1;
        ((C47o) c51870P7l).A00 = -1;
        c51870P7l.A03 = false;
        c51870P7l.A02 = obj;
        C111185Jg c111185Jg2 = c51870P7l.A01;
        if (c111185Jg2 != null) {
            c111185Jg2.A00 = null;
            c111185Jg2.A01 = null;
            c111185Jg2.A02 = null;
        }
        return c51870P7l;
    }

    public C51870P7l A07(Object obj) {
        C51870P7l c51870P7l = this.A04;
        if (c51870P7l == null) {
            C111185Jg c111185Jg = this.A01;
            C51870P7l c51870P7l2 = new C51870P7l(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), this, obj, 2);
            this.A04 = c51870P7l2;
            return c51870P7l2;
        }
        ((C47o) c51870P7l).A02 = 2;
        ((C47o) c51870P7l).A00 = -1;
        c51870P7l.A03 = false;
        c51870P7l.A02 = obj;
        C111185Jg c111185Jg2 = c51870P7l.A01;
        if (c111185Jg2 != null) {
            c111185Jg2.A00 = null;
            c111185Jg2.A01 = null;
            c111185Jg2.A02 = null;
        }
        return c51870P7l;
    }

    public boolean A08(String str) throws C91924Qw {
        if (super.A02 != 2 || this.A03) {
            return false;
        }
        this.A03 = true;
        this.A05 = str;
        C111185Jg c111185Jg = this.A01;
        if (c111185Jg == null || !c111185Jg.A00(str)) {
            return true;
        }
        Object obj = c111185Jg.A03;
        throw new C91924Qw(obj instanceof C4MK ? (C4MK) obj : null, AbstractC10760Rg.A0k(AbstractC76793hO.A00(115), str, "'"));
    }
}
