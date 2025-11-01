package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.BeT */
/* loaded from: classes6.dex */
public final class C24356BeT extends C1H4 {
    public float A00;
    public FbUserSession A01;
    public C26838CkN A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        FbUserSession fbUserSession = this.A01;
        CAZ cazA00 = CAZ.A00(COA.A0K, null);
        C24069BZq c24069BZqA05 = C25448Bwm.A05(c41681s6A0N);
        c24069BZqA05.A2O(fbUserSession);
        C24069BZq.A07(c24069BZqA05, cazA00, this.A03);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c24069BZqA05.A1z(anonymousClass277, 0);
        C25448Bwm c25448BwmA06 = C24069BZq.A06(c24069BZqA05);
        C24750yX.A0C(c25448BwmA06);
        arrayListA0t.add(c25448BwmA06);
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6A0N);
        c22790ArhA05.A0K();
        c22790ArhA05.A2O(AbstractC22353AkE.A02());
        c22790ArhA05.A15(this.A03.AlR());
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC93744aC.A1D(c22790ArhA05, enumC45451zD);
        C2HE c2heA05 = C2H9.A05(c41681s6A0N, 0);
        c2heA05.A2p(this.A03);
        c2heA05.A2h(2132024494);
        c2heA05.A2U();
        c2heA05.A2a();
        c2heA05.A2Q();
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        C22790Arh.A07(c22790ArhA05, c2heA05, anonymousClass2772, 0);
        C2HE c2heA052 = C2H9.A05(c41681s6A0N, 0);
        c2heA052.A2p(this.A03);
        c2heA052.A2h(2132024493);
        AbstractC22357AkI.A1N(c2heA052);
        C22790Arh.A07(c22790ArhA05, c2heA052, anonymousClass277, EnumC45451zD.A06.sizeRes);
        float f = this.A00;
        BZ8 bz8A05 = C25471Bx9.A05(c41681s6A0N);
        bz8A05.A2Q(f);
        MigColorScheme migColorScheme = this.A03;
        bz8A05.A00.A06 = new int[]{migColorScheme.AWr()};
        int iAw9 = migColorScheme.Aw9();
        bz8A05.A00.A02 = migColorScheme.CsG(new C2O6(iAw9, iAw9));
        bz8A05.A2P(2.0f);
        C25471Bx9 c25471Bx9 = bz8A05.A00;
        c25471Bx9.A05 = true;
        c25471Bx9.A04 = "progress";
        bz8A05.A0T();
        bz8A05.A1s(anonymousClass2772, 20.0f);
        C25471Bx9 c25471Bx9A2N = bz8A05.A2N();
        C24750yX.A0C(c25471Bx9A2N);
        c22790ArhA05.A2Q(c25471Bx9A2N);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6A0N);
        c22824AsIA05.A2R(this.A03);
        c22824AsIA05.A2Q(2132024492);
        AbstractC165617oR.A1L(c22824AsIA05, C29966E3h.A00(this, 15));
        AbstractC165617oR.A1J(c22824AsIA05, enumC45451zD, anonymousClass277);
        C22789Arg c22789ArgA06 = C22790Arh.A06(c22824AsIA05.A2N(), c22790ArhA05);
        if (c22789ArgA06 != null) {
            arrayListA0t.add(c22789ArgA06);
        }
        return new C26T(null, null, null, null, null, arrayListA0t, false);
    }
}
