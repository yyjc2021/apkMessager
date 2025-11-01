package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BjG */
/* loaded from: classes6.dex */
public final class C24653BjG extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public MigColorScheme A02;
    public SJ0 A03;
    public InterfaceC21908AcS A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA0d = AbstractC93734aB.A0d();
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22688Apo(38, ((C131016Ek) this.A04).A00.B09(AM8.A00), this));
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = -1214111291L;
        AbstractC22354AkF.A1U(c1083656wA0c, c479229a, 2132018566);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        MigColorScheme migColorScheme = this.A02;
        AbstractC22355AkG.A1S(c1083656wA0c, D12.A00(migColorScheme, "partnership_toggle_transition_key", "", zA1Y));
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A04 = new C22959AuW(20, c273418wA0d, c2jgA00, this);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0c.A00(), C58G.A05(c41681s62));
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V, 2132030069);
        c2heA0n.A2V();
        c2heA0n.A2W();
        c2heA0n.A2l(C29W.A05);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1H(c2heA0n, enumC45451zD);
        AbstractC165617oR.A1G(c2heA0n, enumC45451zD);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
