package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class Ev4 extends C1H4 {
    public MigColorScheme A00;
    public CharSequence A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A01;
        if (charSequence == null) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A00, 0);
        c2heA0p.A2b();
        c2heA0p.A2U();
        c2heA0p.A2p(this.A00);
        c2heA0p.A2g(1);
        c2heA0p.A2q(charSequence);
        c2heA0p.A2Q();
        AbstractC93744aC.A1H(c2h4A00, c2heA0p);
        return C2H5.A0V(c41681s6, c2h4A00);
    }
}
