package p000X;

/* renamed from: X.3tD */
/* loaded from: classes3.dex */
public final class C83073tD extends C47o {
    public C111185Jg A00;
    public Object A01;
    public String A02;
    public boolean A03;
    public C83073tD A04;
    public final C83073tD A05;

    public C83073tD(C111185Jg c111185Jg, C83073tD c83073tD, int i) {
        super.A02 = i;
        this.A05 = c83073tD;
        super.A01 = c83073tD == null ? 0 : ((C47o) c83073tD).A01 + 1;
        this.A00 = c111185Jg;
        super.A00 = -1;
    }

    public int A06() {
        int i = super.A02;
        if (i == 2) {
            if (!this.A03) {
                return 5;
            }
            this.A03 = false;
            super.A00++;
            return 2;
        }
        int i2 = super.A00;
        if (i == 1) {
            super.A00 = i2 + 1;
            if (i2 >= 0) {
                return 1;
            }
        } else {
            int i3 = i2 + 1;
            super.A00 = i3;
            if (i3 != 0) {
                return 3;
            }
        }
        return 0;
    }

    public int A07(String str) {
        if (super.A02 != 2 || this.A03) {
            return 4;
        }
        this.A03 = true;
        this.A02 = str;
        C111185Jg c111185Jg = this.A00;
        if (c111185Jg == null || !c111185Jg.A00(str)) {
            return super.A00 < 0 ? 0 : 1;
        }
        Object obj = c111185Jg.A03;
        throw new C91924Qw(obj instanceof C4MK ? (C4MK) obj : null, AbstractC10760Rg.A0k("Duplicate field '", str, "'"));
    }

    public C83073tD A08() {
        C83073tD c83073tD = this.A04;
        if (c83073tD == null) {
            C111185Jg c111185Jg = this.A00;
            C83073tD c83073tD2 = new C83073tD(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), this, 1);
            this.A04 = c83073tD2;
            return c83073tD2;
        }
        ((C47o) c83073tD).A02 = 1;
        ((C47o) c83073tD).A00 = -1;
        c83073tD.A02 = null;
        c83073tD.A03 = false;
        c83073tD.A01 = null;
        C111185Jg c111185Jg2 = c83073tD.A00;
        if (c111185Jg2 != null) {
            c111185Jg2.A00 = null;
            c111185Jg2.A01 = null;
            c111185Jg2.A02 = null;
        }
        return c83073tD;
    }

    public C83073tD A09() {
        C83073tD c83073tD = this.A04;
        if (c83073tD == null) {
            C111185Jg c111185Jg = this.A00;
            C83073tD c83073tD2 = new C83073tD(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), this, 2);
            this.A04 = c83073tD2;
            return c83073tD2;
        }
        ((C47o) c83073tD).A02 = 2;
        ((C47o) c83073tD).A00 = -1;
        c83073tD.A02 = null;
        c83073tD.A03 = false;
        c83073tD.A01 = null;
        C111185Jg c111185Jg2 = c83073tD.A00;
        if (c111185Jg2 != null) {
            c111185Jg2.A00 = null;
            c111185Jg2.A01 = null;
            c111185Jg2.A02 = null;
        }
        return c83073tD;
    }

    public C83073tD A0A(Object obj) {
        C83073tD c83073tD = this.A04;
        if (c83073tD == null) {
            C111185Jg c111185Jg = this.A00;
            C83073tD c83073tD2 = new C83073tD(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), this, obj, 1);
            this.A04 = c83073tD2;
            return c83073tD2;
        }
        ((C47o) c83073tD).A02 = 1;
        ((C47o) c83073tD).A00 = -1;
        c83073tD.A02 = null;
        c83073tD.A03 = false;
        c83073tD.A01 = obj;
        C111185Jg c111185Jg2 = c83073tD.A00;
        if (c111185Jg2 != null) {
            c111185Jg2.A00 = null;
            c111185Jg2.A01 = null;
            c111185Jg2.A02 = null;
        }
        return c83073tD;
    }

    public C83073tD A0B(Object obj) {
        C83073tD c83073tD = this.A04;
        if (c83073tD == null) {
            C111185Jg c111185Jg = this.A00;
            C83073tD c83073tD2 = new C83073tD(c111185Jg == null ? null : new C111185Jg(c111185Jg.A03), this, obj, 2);
            this.A04 = c83073tD2;
            return c83073tD2;
        }
        ((C47o) c83073tD).A02 = 2;
        ((C47o) c83073tD).A00 = -1;
        c83073tD.A02 = null;
        c83073tD.A03 = false;
        c83073tD.A01 = obj;
        C111185Jg c111185Jg2 = c83073tD.A00;
        if (c111185Jg2 != null) {
            c111185Jg2.A00 = null;
            c111185Jg2.A01 = null;
            c111185Jg2.A02 = null;
        }
        return c83073tD;
    }

    public C83073tD(C111185Jg c111185Jg, C83073tD c83073tD, Object obj, int i) {
        super.A02 = i;
        this.A05 = c83073tD;
        super.A01 = ((C47o) c83073tD).A01 + 1;
        this.A00 = c111185Jg;
        super.A00 = -1;
        this.A01 = obj;
    }
}
