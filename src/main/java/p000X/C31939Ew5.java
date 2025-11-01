package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ew5 */
/* loaded from: classes7.dex */
public final class C31939Ew5 extends C1H4 {
    public FbUserSession A00;
    public C33968Fz2 A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        MigColorScheme migColorScheme = this.A02;
        String str = this.A06;
        C41681s6 c41681s6 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1T(c2heA05, str);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c2heA05, EnumC45451zD.A04, anonymousClass277);
        c2heA05.A0s(32.0f);
        c2heA05.A1s(anonymousClass277, 32.0f);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        String str2 = this.A03;
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1P(c2heA052, str2);
        c2heA052.A2p(migColorScheme);
        c2heA052.A2Q();
        AbstractC165617oR.A1C(c2heA052, EnumC45451zD.A07);
        AbstractC165617oR.A1J(c2heA052, EnumC45451zD.A06, anonymousClass277);
        AbstractC93744aC.A1H(c2h4A00, c2heA052);
        String str3 = this.A04;
        String str4 = this.A05;
        ImmutableList.Builder builder = ImmutableList.builder();
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        c22765ArHA05.A2T(str3);
        AbstractC165617oR.A1L(c22765ArHA05, new ED7(41, c2h4A00, this));
        c22765ArHA05.A0K();
        c22765ArHA05.A0X(0.0f);
        c22765ArHA05.A2R(migColorScheme);
        builder.add((Object) c22765ArHA05.A2N());
        C22765ArH c22765ArHA052 = C22766ArI.A05(c41681s6);
        c22765ArHA052.A2T(str4);
        AbstractC165617oR.A1L(c22765ArHA052, new ED7(42, c2h4A00, this));
        c22765ArHA052.A0K();
        c22765ArHA052.A0X(0.0f);
        c22765ArHA052.A2R(migColorScheme);
        builder.add((Object) c22765ArHA052.A2N());
        C83P c83pA05 = C83O.A05(c41681s6);
        c83pA05.A2S(builder.build());
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        c83pA05.A2P(AbstractC165607oQ.A02(enumC45451zD));
        c83pA05.A2R(AbstractC165607oQ.A02(enumC45451zD));
        AbstractC165617oR.A1J(c83pA05, EnumC45451zD.A03, AnonymousClass277.ALL);
        return AbstractC165617oR.A0H(c83pA05.A2N(), c41681s6A0N, c2h4A00);
    }
}
