package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BsQ */
/* loaded from: classes6.dex */
public final class C25213BsQ extends C1H4 {
    public static final long A04 = AbstractC165627oS.A0E();
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function1 A02;
    public boolean A03;

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC93754aD.A0S(num, 100.0f, 0), num, C28u.CENTER);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C24064BZl c24064BZlA05 = C25372BvY.A05(c2h4A0V.A00);
        LightColorScheme.A00();
        C24064BZl.A06(c2h4A0V, c24064BZlA05, this.A01);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0S);
    }

    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q, CK3 ck3, String str, String str2) {
        AbstractC272018e.A05(82137);
        ImmutableList.Builder builder = ImmutableList.builder();
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(migColorScheme, 0);
        builder.add((Object) AbstractC22601AoK.A01(enumC45771zl, migColorScheme, ""));
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0V(C0RG.A01, AnonymousClass001.A0K(), 2), C22403Al3.A02(this, ck3, 35), 2);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c2h4A0V.A00;
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A08(str);
        c1083656wA0c.A07(str2);
        return AbstractC165617oR.A0J(AbstractC22364AkP.A0W(fbUserSession, c41681s6, c1083656wA0c, migColorScheme, builder), c41681s6AgU, c2h4A0V, c29xA0W);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long j = A04;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, zA1b ? 1 : 0, j), zA1b ? 1 : 0, j);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iBHB = this.A01.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC22358AkJ.A0n(num, iBHB), num, zA1b ? 1 : 0);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (this.A03) {
            c2h4A0V2.A00(A06(c2h4A0V2, CK3.A05, AbstractC480029j.A08(c2h4A0V2, 2132023804), AbstractC480029j.A08(c2h4A0V2, 2132023803)));
            c2h4A0V2.A00(A05(c2h4A0V2));
            c2h4A0V2.A00(A06(c2h4A0V2, CK3.A06, AbstractC480029j.A08(c2h4A0V2, 2132023808), AbstractC480029j.A08(c2h4A0V2, 2132023807)));
            c2h4A0V2.A00(A05(c2h4A0V2));
            c2h4A0V2.A00(A06(c2h4A0V2, CK3.A03, AbstractC480029j.A08(c2h4A0V2, 2132023800), AbstractC480029j.A08(c2h4A0V2, 2132023799)));
        } else {
            c2h4A0V2.A00(A06(c2h4A0V2, CK3.A04, AbstractC480029j.A08(c2h4A0V2, 2132023802), AbstractC480029j.A08(c2h4A0V2, 2132023801)));
            c2h4A0V2.A00(A05(c2h4A0V2));
            c2h4A0V2.A00(A06(c2h4A0V2, CK3.A02, AbstractC480029j.A08(c2h4A0V2, 2132023798), AbstractC480029j.A08(c2h4A0V2, 2132023797)));
        }
        return AbstractC165607oQ.A0Y(new C22828AsM(C2H5.A03(c41681s62, c2h4A0V2), c29xA0a, null, null, null, null, jA04, jA04, zA1b, zA1b, zA1b, zA1b, true, true), c41681s6, c2h4A0V, c29xA0K);
    }
}
