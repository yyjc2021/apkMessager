package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BbF */
/* loaded from: classes6.dex */
public final class C24156BbF extends C1H4 {
    public MigColorScheme A00;
    public String A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A1O, zA1b ? 1 : 0, AbstractC22357AkI.A08());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A00;
        c2heA05.A2p(migColorScheme);
        AbstractC22363AkO.A1Q(c2heA05, 2132023153);
        c2heA05.A2S();
        c2heA05.A0s(118.0f);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s62, c2h4A0V, migColorScheme, c2heA05, zA1b ? 1 : 0);
        CharSequence charSequenceA0K = this.A01;
        if (charSequenceA0K == null) {
            charSequenceA0K = c41681s62.A0K(2132023152);
        }
        AbstractC22358AkJ.A1R(c2heA0Y, charSequenceA0K);
        c2heA0Y.A2S();
        c2heA0Y.A0s(12.0f);
        c2heA0Y.A0u(40.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
    }
}
