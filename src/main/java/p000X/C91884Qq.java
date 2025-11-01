package p000X;

/* renamed from: X.4Qq */
/* loaded from: classes3.dex */
public final class C91884Qq extends C47o {
    public int A00;
    public C91884Qq A01 = null;
    public Object A02;
    public String A03;
    public final C111185Jg A04;
    public final C91884Qq A05;

    public C91884Qq(C111185Jg c111185Jg, C91884Qq c91884Qq, int i, int i2) {
        this.A05 = c91884Qq;
        this.A04 = c111185Jg;
        super.A02 = i;
        this.A00 = i2;
        super.A00 = -1;
        super.A01 = c91884Qq == null ? 0 : ((C47o) c91884Qq).A01 + 1;
    }

    public void A06(String str) throws C79393mV {
        this.A03 = str;
        C111185Jg c111185Jg = this.A04;
        if (c111185Jg == null || !c111185Jg.A00(str)) {
            return;
        }
        String strA0k = AbstractC10760Rg.A0k("Duplicate field '", str, "'");
        Object obj = c111185Jg.A03;
        C83703uc c83703ucA20 = obj instanceof AbstractC78133k5 ? ((AbstractC78133k5) obj).A20() : null;
        C79393mV c79393mV = new C79393mV(strA0k, (Throwable) null);
        c79393mV._location = c83703ucA20;
        c79393mV.A00 = null;
        throw c79393mV;
    }

    @Override // p000X.C47o
    public String toString() {
        char c;
        StringBuilder sbA0l = AnonymousClass001.A0l(64);
        int i = super.A02;
        if (i != 0) {
            if (i == 1) {
                sbA0l.append('[');
                int i2 = super.A00;
                if (i2 < 0) {
                    i2 = 0;
                }
                sbA0l.append(i2);
                c = ']';
            } else if (i == 2) {
                sbA0l.append('{');
                String str = this.A03;
                char c2 = '?';
                if (str != null) {
                    c2 = '\"';
                    sbA0l.append('\"');
                    C38511lY.A00(sbA0l, str);
                }
                sbA0l.append(c2);
                c = '}';
            }
            sbA0l.append(c);
        } else {
            sbA0l.append("/");
        }
        return sbA0l.toString();
    }
}
