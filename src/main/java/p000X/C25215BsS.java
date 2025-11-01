package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.BsS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25215BsS extends C1H4 {
    public static final List A06;
    public static final List A07;
    public FbUserSession A00;
    public C27445CvE A01;
    public CKL A02;
    public MigColorScheme A03;
    public Set A04;
    public boolean A05;

    static {
        CKL ckl = CKL.A06;
        CKL ckl2 = CKL.A07;
        CKL ckl3 = CKL.A03;
        CKL ckl4 = CKL.A04;
        CKL ckl5 = CKL.A05;
        CKL ckl6 = CKL.A02;
        CKL ckl7 = CKL.A09;
        A06 = AbstractC16250gj.A1H(ckl, ckl2, ckl3, ckl4, ckl5, ckl6, ckl7);
        A07 = AbstractC16250gj.A1H(ckl, ckl2, ckl3, ckl4, ckl5, ckl6, ckl7);
    }

    private final C109625Cf A05(EnumC34141dR enumC34141dR) {
        Integer num = C0RG.A0C;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(migColorScheme, 0);
        return AbstractC26536CfK.A00(enumC34141dR, EnumC44601xd.A09, EnumC45781zm.A0J, migColorScheme, num, 0);
    }

    public static void A06(C25215BsS c25215BsS, C27858DAo c27858DAo, C49D c49d, int i) {
        c27858DAo.A08(AbstractC480029j.A08(c49d, i));
        c27858DAo.A0B = !c25215BsS.A05;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27858DAo c27858DAoA00;
        MigColorScheme migColorScheme;
        CKL ckl;
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A03.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Set set = this.A04;
        if (!set.contains(this.A02) && !set.isEmpty()) {
            AbstractC272018e.A05(82133);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        MigColorScheme migColorScheme2 = this.A03;
        c93934aXA0X.A2T(migColorScheme2);
        c93934aXA0X.A2a(zA1b);
        C28261DSh.A02(migColorScheme2, c93934aXA0X, this, 128);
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
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V3, 2132031789);
        c2heA05.A2a();
        c2heA05.A2D(true);
        c2heA05.A2U();
        c2heA05.A2p(this.A03);
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD2);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        AbstractC165617oR.A1H(c2heA05, enumC45451zD3);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s64, c2h4A0V3, c2heA05, zA1b ? 1 : 0);
        AbstractC165607oQ.A1S(c2heA0e, c2h4A0V3, 2132031774);
        c2heA0e.A2p(this.A03);
        c2heA0e.A2Q();
        c2heA0e.A2c();
        c2heA0e.A2V();
        AbstractC165617oR.A1H(c2heA0e, enumC45451zD3);
        AbstractC22362AkN.A1N(c2heA0e, enumC45451zD, enumC45451zD2);
        AbstractC22361AkM.A1E(c41681s63, c2h4A0V3, c2h4A0V2, c29xA0J, c2heA0e);
        DBB dbbA00 = AbstractC22358AkJ.A0k().A00(c41681s63, this.A03);
        List list = A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (this.A04.contains(obj)) {
                arrayListA0t2.add(obj);
            }
        }
        arrayListA0t.addAll(arrayListA0t2);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            switch (((CKL) it.next()).ordinal()) {
                case 0:
                    c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A00 = A05(EnumC34141dR.A2c);
                    C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132031788);
                    A06(this, c27858DAoA00, c2h4A0V2, 2132031787);
                    C27858DAo.A04(c27858DAoA00, this, 79);
                    migColorScheme = this.A03;
                    ckl = CKL.A07;
                    i = 48;
                    c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C22452Als.A00(this, i), 149), migColorScheme, "", C18O.A1W(this.A02, ckl));
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                case 1:
                    c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A00 = A05(EnumC34141dR.A2Q);
                    C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132031784);
                    A06(this, c27858DAoA00, c2h4A0V2, 2132031783);
                    C27858DAo.A04(c27858DAoA00, this, 77);
                    migColorScheme = this.A03;
                    ckl = CKL.A05;
                    i = 46;
                    c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C22452Als.A00(this, i), 149), migColorScheme, "", C18O.A1W(this.A02, ckl));
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                case 2:
                    c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A00 = A05(EnumC34141dR.A10);
                    C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132031776);
                    A06(this, c27858DAoA00, c2h4A0V2, 2132031775);
                    C27858DAo.A04(c27858DAoA00, this, 73);
                    migColorScheme = this.A03;
                    ckl = CKL.A09;
                    i = 42;
                    c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C22452Als.A00(this, i), 149), migColorScheme, "", C18O.A1W(this.A02, ckl));
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                case 3:
                    c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A00 = A05(EnumC34141dR.A3X);
                    C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132031778);
                    A06(this, c27858DAoA00, c2h4A0V2, 2132031777);
                    C27858DAo.A04(c27858DAoA00, this, 74);
                    migColorScheme = this.A03;
                    ckl = CKL.A02;
                    i = 43;
                    c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C22452Als.A00(this, i), 149), migColorScheme, "", C18O.A1W(this.A02, ckl));
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                case 4:
                case 5:
                    c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A00 = A05(EnumC34141dR.A0z);
                    C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132031780);
                    A06(this, c27858DAoA00, c2h4A0V2, 2132031779);
                    C27858DAo.A04(c27858DAoA00, this, 75);
                    migColorScheme = this.A03;
                    ckl = CKL.A03;
                    i = 44;
                    c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C22452Als.A00(this, i), 149), migColorScheme, "", C18O.A1W(this.A02, ckl));
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                case 6:
                    c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A00 = A05(EnumC34141dR.A2d);
                    C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132031786);
                    A06(this, c27858DAoA00, c2h4A0V2, 2132031785);
                    C27858DAo.A04(c27858DAoA00, this, 78);
                    migColorScheme = this.A03;
                    ckl = CKL.A06;
                    i = 47;
                    c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C22452Als.A00(this, i), 149), migColorScheme, "", C18O.A1W(this.A02, ckl));
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                case 7:
                    c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A00 = A05(EnumC34141dR.A30);
                    C27858DAo.A03(c27858DAoA00, c2h4A0V2, 2132031782);
                    A06(this, c27858DAoA00, c2h4A0V2, 2132031781);
                    C27858DAo.A04(c27858DAoA00, this, 76);
                    migColorScheme = this.A03;
                    ckl = CKL.A04;
                    i = 45;
                    c27858DAoA00.A03 = AbstractC156247Uk.A00(DFG.A00(C22452Als.A00(this, i), 149), migColorScheme, "", C18O.A1W(this.A02, ckl));
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                default:
                    throw C18N.A16();
            }
        }
        AbstractC165627oS.A1I(dbbA00.A0A(), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V2, AbstractC22362AkN.A0M(AbstractC22363AkO.A0K(AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0q(num2, 1.0f, 1), 1), EnumC45451zD.A06, zA1b ? 1 : 0), enumC45451zD2.A00() * 4 * this.A04.size(), zA1b ? 1 : 0));
        C22826AsK.A07(C2H5.A03(c41681s62, c2h4A0V2), c2h4A0V, c22826AsKA05);
        C29X c29xA0Y = AbstractC22362AkN.A0Y(C61692qy.A01(null, num, c28u, 1), AbstractC22353AkE.A0n(zA1b ? 1 : 0, C18O.A05(enumC45451zD2)), zA1b ? 1 : 0, C18O.A05(enumC45451zD2));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        U9Q u9q = C25172Brd.A06;
        AbstractC22358AkJ.A1C(new C25172Brd(DFG.A00(this, MapboxConstants.ANIMATION_DURATION_SHORT), this.A03, AbstractC480029j.A08(c2h4A0V4, 2132031773), "", this.A05, true), c41681s62, c2h4A0V4, c2h4A0V, c29xA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
