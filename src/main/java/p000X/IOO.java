package p000X;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IOO extends C1H4 {
    public C23146Axx A00;
    public static final EnumC40032Iyw A02 = EnumC40032Iyw.A03;
    public static final EnumC40032Iyw A01 = EnumC40032Iyw.A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC40032Iyw enumC40032Iyw;
        int i;
        C24750yX.A0G(c479229a, 0);
        C23146Axx c23146Axx = this.A00;
        C41803Jns c41803JnsA00 = JHN.A00(c23146Axx.A03, null);
        Object objA00 = C2J4.A00(c479229a, C43730KkE.A00, new Object[0]);
        C27631Cyx c27631Cyx = (C27631Cyx) AbstractC51082Nu.A00(c479229a, c23146Axx.A0C);
        boolean zA1U = AnonymousClass001.A1U(AbstractC51082Nu.A00(c479229a, c23146Axx.A0A));
        int iA00 = AbstractC22359AkK.A00(c479229a, AbstractC36435HSq.A1N(c479229a, 35), new Object[0]);
        C2JI.A00(c479229a, C43764Kkm.A00(c27631Cyx, objA00, this, 47), new Object[]{c23146Axx});
        List list = c27631Cyx.A01;
        if (list == null || list.isEmpty()) {
            C29Y c29y = C29X.A02;
            return C2H5.A0Q(c479229a.A06, AbstractC165637oT.A0J(null, 560.0d, 0));
        }
        C29Y c29y2 = C29X.A02;
        long jA05 = AbstractC165617oR.A05();
        Integer num = C0RG.A0I;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026835);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        long jA0F = AbstractC165627oS.A0F();
        C39688ItG c39688ItGA00 = C39688ItG.A00(jA0F);
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        c2h4A0V2.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItGA00, strA08, null, null, null, 0, 0, false));
        if (zA1U) {
            enumC40032Iyw = A02;
            i = 2132035340;
        } else {
            enumC40032Iyw = A01;
            i = 2132035341;
        }
        String strA082 = AbstractC480029j.A08(c2h4A0V2, i);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(null, num2, c2gd, 1), num2, 0.0d, 1);
        long jA0E = AbstractC165627oS.A0E();
        Integer num3 = C0RG.A00;
        C29X c29xA0P = AbstractC165647oU.A0P(c29xA0O, num3, 0, jA0E);
        long jA0B = AbstractC165627oS.A0B();
        c2h4A0V2.A00(new IQN(C61682qx.A00(c29xA0P, C0RG.A0G, 0, jA0B), enumC40032Iyw, null, null, Integer.valueOf(iA00), strA082, AbstractC36435HSq.A1N(this, 34), 12, true));
        int i2 = 0;
        c2h4A0V.A00(C2H5.A0U(c41681s62, c2h4A0V2));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(72.0d);
        Integer num4 = C0RG.A0A;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(null, num4, 0, jDoubleToRawLongBits), num3, C43982KoZ.A00(c41803JnsA00, 31));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i3 = 0;
        for (Object obj : list) {
            i2++;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            CZI czi = (CZI) obj;
            String str = czi.A02;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str2 = czi.A03;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str3 = czi.A06;
            String str4 = czi.A07;
            String str5 = czi.A04;
            Integer numValueOf = str5 != null ? Integer.valueOf(Color.parseColor(str5)) : null;
            C40333JAc c40333JAc = new C40333JAc();
            c40333JAc.A00 = i3;
            c40333JAc.A03 = str;
            c40333JAc.A05 = str2;
            c40333JAc.A04 = str4;
            c40333JAc.A02 = str3;
            c40333JAc.A01 = numValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c40333JAc);
            i3 = i2;
        }
        C43982KoZ c43982KoZA00 = C43982KoZ.A00(this, 32);
        C36486HVd c36486HVd = new C36486HVd(19, c27631Cyx, objA00, this);
        IM8 im8 = new IM8();
        im8.A00 = arrayListA1R;
        im8.A02 = c43982KoZA00;
        im8.A01 = c36486HVd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(im8, c41681s62, c2h4A0V3, c2h4A0V, c29xA0Y);
        C29X c29xA002 = C61682qx.A00(null, num4, 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V4.A00(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0g, C39688ItG.A00(jA0F), AbstractC480029j.A08(c2h4A0V4, 2132026834), null, null, null, 0, 0, false));
        C29X c29xA0O2 = AbstractC165637oT.A0O(null, num, 12.0d, 0);
        C41681s6 c41681s63 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        String strA083 = AbstractC480029j.A08(c2h4A0V5, 2132026833);
        Integer num5 = C0RG.A01;
        c2h4A0V5.A00(new C38563IQe(null, null, null, null, null, null, null, strA083, num5, num2, num5, 4, 4, new C29113DnM(3, this, c41803JnsA00, objA00, c27631Cyx), true));
        AbstractC165627oS.A1I(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num4, 0, jA0B)), null, null, null, null, null, null, AbstractC480029j.A08(c2h4A0V5, 2132026836), num5, C0RG.A0N, num5, 4, 4, new HZE(4, this, c41803JnsA00), true), c41681s63, c2h4A0V5, c2h4A0V4, c29xA0O2);
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
