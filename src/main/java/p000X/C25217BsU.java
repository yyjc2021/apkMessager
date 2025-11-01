package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.BsU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25217BsU extends C1H4 {
    public static final List A07 = AbstractC16250gj.A1H(CK8.A03, CK8.A04, CK8.A02, CK8.A06);
    public FbUserSession A00;
    public CK8 A01;
    public CK8 A02;
    public C26855Ckf A03;
    public MigColorScheme A04;
    public Set A05;
    public boolean A06;

    private final C109625Cf A05(EnumC34141dR enumC34141dR) {
        Integer num = C0RG.A0C;
        MigColorScheme migColorScheme = this.A04;
        C24750yX.A0G(migColorScheme, 0);
        return AbstractC26536CfK.A00(enumC34141dR, EnumC44601xd.A09, EnumC45781zm.A0J, migColorScheme, num, 0);
    }

    public static void A06(C25217BsU c25217BsU, C27858DAo c27858DAo, C49D c49d, int i) {
        c27858DAo.A08(AbstractC480029j.A08(c49d, i));
        c27858DAo.A0B = !c25217BsU.A06;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27858DAo c27858DAoA00;
        MigColorScheme migColorScheme;
        CK8 ck8;
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A04.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Set set = this.A05;
        if (!set.contains(this.A02) || !set.contains(this.A01)) {
            AbstractC272018e.A05(82133);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        MigColorScheme migColorScheme2 = this.A04;
        c93934aXA0X.A2T(migColorScheme2);
        c93934aXA0X.A2a(zA1b);
        C28261DSh.A02(migColorScheme2, c93934aXA0X, this, 112);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
        C28u c28u = C28u.CENTER;
        c22826AsKA05.A1o(c28u);
        c22826AsKA05.A0Y(1.0f);
        c22826AsKA05.A2S(true);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0J = AbstractC22363AkO.A0J(c29xA01, enumC45451zD, zA1b ? 1 : 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s64, zA1b ? 1 : 0);
        c2heA05.A0Y(1.0f);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V3, 2132018128);
        c2heA05.A2a();
        c2heA05.A2U();
        c2heA05.A2p(this.A04);
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD2);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        AbstractC165617oR.A1H(c2heA05, enumC45451zD3);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s64, c2h4A0V3, c2heA05, zA1b ? 1 : 0);
        AbstractC165607oQ.A1S(c2heA0e, c2h4A0V3, 2132018119);
        c2heA0e.A2p(this.A04);
        c2heA0e.A2Q();
        c2heA0e.A2c();
        c2heA0e.A2V();
        AbstractC165617oR.A1H(c2heA0e, enumC45451zD3);
        AbstractC22362AkN.A1N(c2heA0e, enumC45451zD, enumC45451zD2);
        AbstractC22361AkM.A1E(c41681s63, c2h4A0V3, c2h4A0V2, c29xA0J, c2heA0e);
        DBB dbbA00 = AbstractC22358AkJ.A0k().A00(c41681s63, this.A04);
        CK8 ck82 = this.A01;
        ArrayList arrayListA1E = AbstractC16250gj.A1E(ck82);
        List list = A07;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (obj != ck82 && this.A05.contains(obj)) {
                arrayListA0t.add(obj);
            }
        }
        arrayListA1E.addAll(arrayListA0t);
        Iterator it = arrayListA1E.iterator();
        while (it.hasNext()) {
            int iOrdinal = ((CK8) it.next()).ordinal();
            if (iOrdinal == 1) {
                c27858DAoA00 = C27858DAo.A00();
                c27858DAoA00.A00 = A05(EnumC34141dR.A0z);
                C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132018125);
                A06(this, c27858DAoA00, c2h4A0V2, 2132018124);
                C27858DAo.A04(c27858DAoA00, this, 64);
                migColorScheme = this.A04;
                ck8 = CK8.A03;
                i = 10;
            } else if (iOrdinal == 2) {
                c27858DAoA00 = C27858DAo.A00();
                c27858DAoA00.A00 = A05(EnumC34141dR.A2Q);
                C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132018121);
                A06(this, c27858DAoA00, c2h4A0V2, 2132018120);
                C27858DAo.A04(c27858DAoA00, this, 66);
                migColorScheme = this.A04;
                ck8 = CK8.A06;
                i = 12;
            } else if (iOrdinal == zA1b) {
                c27858DAoA00 = C27858DAo.A00();
                c27858DAoA00.A00 = A05(EnumC34141dR.A2c);
                C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132018127);
                A06(this, c27858DAoA00, c2h4A0V2, 2132018126);
                C27858DAo.A04(c27858DAoA00, this, 65);
                migColorScheme = this.A04;
                ck8 = CK8.A04;
                i = 11;
            } else if (iOrdinal == 3) {
                c27858DAoA00 = C27858DAo.A00();
                c27858DAoA00.A00 = A05(EnumC34141dR.A3X);
                C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132018123);
                A06(this, c27858DAoA00, c2h4A0V2, 2132018122);
                C27858DAo.A04(c27858DAoA00, this, 63);
                migColorScheme = this.A04;
                ck8 = CK8.A02;
                i = 9;
            }
            c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C29671DwQ.A00(this, i), 131), migColorScheme, "", C18O.A1W(this.A02, ck8));
            C27858DAo.A01(dbbA00, c27858DAoA00);
        }
        AbstractC165627oS.A1I(dbbA00.A0A(), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V2, AbstractC22362AkN.A0M(AbstractC22363AkO.A0K(AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0q(num2, 1.0f, 1), 1), EnumC45451zD.A06, zA1b ? 1 : 0), enumC45451zD2.A00() * 4 * this.A05.size(), zA1b ? 1 : 0));
        C22826AsK.A07(C2H5.A03(c41681s62, c2h4A0V2), c2h4A0V, c22826AsKA05);
        C29X c29xA0Y = AbstractC22362AkN.A0Y(C61692qy.A01(null, num, c28u, 1), AbstractC22353AkE.A0n(zA1b ? 1 : 0, C18O.A05(enumC45451zD2)), zA1b ? 1 : 0, C18O.A05(enumC45451zD2));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        U9Q u9q = C25172Brd.A06;
        AbstractC22358AkJ.A1C(new C25172Brd(DFG.A00(this, 132), this.A04, AbstractC480029j.A08(c2h4A0V4, 2132029544), null, this.A06, true), c41681s62, c2h4A0V4, c2h4A0V, c29xA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
