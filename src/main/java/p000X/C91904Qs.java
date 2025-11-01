package p000X;

/* renamed from: X.4Qs */
/* loaded from: classes3.dex */
public final class C91904Qs extends C47o {
    public C111175Jf A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public C91904Qs A04;
    public final C91904Qs A05;

    public C91904Qs(C111175Jf c111175Jf, C91904Qs c91904Qs, int i, boolean z) {
        super.A02 = i;
        this.A05 = c91904Qs;
        super.A01 = c91904Qs == null ? 0 : ((C47o) c91904Qs).A01 + 1;
        this.A00 = c111175Jf;
        super.A00 = -1;
        this.A03 = z;
        this.A02 = false;
    }

    private void A00(StringBuilder sb) {
        char c;
        C91904Qs c91904Qs = this.A05;
        if (c91904Qs != null) {
            c91904Qs.A00(sb);
        }
        int i = super.A02;
        if (i == 2) {
            sb.append('{');
            String str = this.A01;
            char c2 = '?';
            if (str != null) {
                c2 = '\"';
                sb.append('\"');
                sb.append(str);
            }
            sb.append(c2);
            c = '}';
        } else {
            if (i != 1) {
                sb.append("/");
                return;
            }
            sb.append('[');
            int i2 = super.A00;
            if (i2 < 0) {
                i2 = 0;
            }
            sb.append(i2);
            c = ']';
        }
        sb.append(c);
    }

    public EnumC39391nP A06() {
        if (!this.A03) {
            this.A03 = true;
            return super.A02 == 2 ? EnumC39391nP.A06 : EnumC39391nP.A05;
        }
        if (!this.A02 || super.A02 != 2) {
            return null;
        }
        this.A02 = false;
        return EnumC39391nP.A03;
    }

    public C91904Qs A07(C111175Jf c111175Jf, boolean z) {
        C91904Qs c91904Qs = this.A04;
        if (c91904Qs == null) {
            C91904Qs c91904Qs2 = new C91904Qs(c111175Jf, this, 1, z);
            this.A04 = c91904Qs2;
            return c91904Qs2;
        }
        ((C47o) c91904Qs).A02 = 1;
        c91904Qs.A00 = c111175Jf;
        ((C47o) c91904Qs).A00 = -1;
        c91904Qs.A01 = null;
        c91904Qs.A03 = z;
        c91904Qs.A02 = false;
        return c91904Qs;
    }

    public C91904Qs A08(C111175Jf c111175Jf, boolean z) {
        C91904Qs c91904Qs = this.A04;
        if (c91904Qs == null) {
            C91904Qs c91904Qs2 = new C91904Qs(c111175Jf, this, 2, z);
            this.A04 = c91904Qs2;
            return c91904Qs2;
        }
        ((C47o) c91904Qs).A02 = 2;
        c91904Qs.A00 = c111175Jf;
        ((C47o) c91904Qs).A00 = -1;
        c91904Qs.A01 = null;
        c91904Qs.A03 = z;
        c91904Qs.A02 = false;
        return c91904Qs;
    }

    public void A09() {
        if (super.A02 != 2) {
            super.A00++;
        }
    }

    @Override // p000X.C47o
    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(64);
        A00(sbA0l);
        return sbA0l.toString();
    }
}
