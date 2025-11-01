package p000X;

/* renamed from: X.Hdu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36825Hdu {
    public final C36819Hdn A00;
    public final HTZ A01;

    public C36825Hdu(C36819Hdn c36819Hdn, HTZ htz) {
        C24750yX.A0G(htz, 1);
        this.A01 = htz;
        this.A00 = c36819Hdn;
    }

    public boolean A00(C36825Hdu c36825Hdu) {
        C24750yX.A0G(c36825Hdu, 0);
        if (!C0FU.A00(this.A01, c36825Hdu.A01)) {
            return false;
        }
        long j = this.A00.A00;
        long j2 = c36825Hdu.A00.A00;
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        return j == j2;
    }
}
