package p000X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bra */
/* loaded from: classes6.dex */
public final class C25169Bra extends C1H4 {
    public static final int[] A06 = {Color.parseColor("#EAD0D3"), Color.parseColor("#F0EFF2"), Color.parseColor("#E1E4ED")};
    public final FbUserSession A00;
    public final CJJ A01;
    public final C53292Zf A02;
    public final String A03;
    public final Function0 A04;
    public final C1GB A05;

    public C25169Bra(FbUserSession fbUserSession, C1GB c1gb, CJJ cjj, C53292Zf c53292Zf, String str, Function0 function0) {
        AbstractC22363AkO.A1V(c1gb, str, c53292Zf, cjj, function0);
        this.A00 = fbUserSession;
        this.A05 = c1gb;
        this.A03 = str;
        this.A02 = c53292Zf;
        this.A01 = cjj;
        this.A04 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0J;
        C24750yX.A0G(c479229a, 0);
        boolean zA1Z = AbstractC22355AkG.A1Z(this.A00, this.A03);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29240DpR.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29244DpV.A00);
        Object objA00 = c2jgA002.A00();
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29237DpO.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29238DpP.A00);
        Boolean bool = (Boolean) c2jgA003.A00();
        boolean zBooleanValue = bool.booleanValue();
        C2JG c2jgA004 = C2JB.A00(c479229a, C29243DpU.A00);
        Boolean bool2 = (Boolean) c2jgA004.A00();
        boolean zBooleanValue2 = bool2.booleanValue();
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C22445All(this, 1), new Object[0]);
        Object objA002 = C2J4.A00(c479229a, C29239DpQ.A00, new Object[0]);
        Object objA003 = C2J4.A00(c479229a, C22408Al8.A08(c2jgA003, c479229a, 13), new Object[0]);
        C24750yX.A0C(objA003);
        C27345Ct4 c27345Ct4 = (C27345Ct4) objA003;
        Object objA004 = C2J4.A00(c479229a, new C22445All(this, 2), new Object[0]);
        C24750yX.A0C(objA004);
        Object objA005 = C2J4.A00(c479229a, C22408Al8.A08(c2jgA002, this, 14), new Object[0]);
        C24750yX.A0C(objA005);
        Object objA006 = C2J4.A00(c479229a, C29245DpW.A00, new Object[0]);
        C23952BSp c23952BSp = (C23952BSp) c2jgA00.A00();
        C2J4.A00(c479229a, new C22368AkU(21, objA002, c479229a, this, c2jgA00), new Object[]{c23952BSp != null ? Integer.valueOf(c23952BSp.A00) : null});
        Object objA007 = C2J4.A00(c479229a, new C22552AnX(2, objA005, objA006, c479229a, this, c27345Ct4, objA002), new Object[0]);
        Object objA008 = C2J4.A00(c479229a, C29246DpX.A00, new Object[0]);
        Object objA009 = C2J4.A00(c479229a, C29241DpS.A00, new Object[0]);
        C2JI.A00(c479229a, new C22427AlR(0, c2jgA00, this, C5EN.A00(c479229a, C29242DpT.A00), objA004, zA1Z), AbstractC22352AkD.A1a());
        C2JI.A00(c479229a, new C22534AnD(7, c1075453gA00, c27345Ct4, c2jgA002, objA00, objA005), new Object[]{objA00});
        C23952BSp c23952BSp2 = (C23952BSp) c2jgA00.A00();
        C2JI.A00(c479229a, C22496Ama.A00(objA005, c2jgA00, c27345Ct4, 1), new Object[]{c23952BSp2 != null ? Integer.valueOf(c23952BSp2.A00) : null});
        C2JI.A00(c479229a, new C29122DnV(0, objA005, objA008, this, objA009, zBooleanValue, zBooleanValue2), new Object[]{bool, bool2});
        C2JI.A00(c479229a, C22496Ama.A00(objA006, this, c2jgA002, 2), new Object[]{((BQC) c2jgA002.A00()).A03});
        int i = this.A02.A06;
        float f = i;
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(AbstractC165637oT.A0V(C0RG.A04, C22557Anc.A01(objA007, 11), 2), C0RG.A02, C29792DyZ.A00, 2), C0RG.A1O, 0, AbstractC22352AkD.A04(f * 0.100000024f));
        Integer num = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, false, 2);
        C22557Anc c22557AncA01 = C22557Anc.A01(c2jgA004, 12);
        Integer num2 = C0RG.A0Y;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA01, num2, c22557AncA01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (((BQC) c2jgA002.A00()).A03 == EnumC25888CIi.A03) {
            c1gbA0J = this.A05;
        } else {
            C23021Ava c23021Ava = c27345Ct4.A04;
            c2jgA002.A00();
            long jA05 = AbstractC22352AkD.A05(i);
            Integer num3 = C0RG.A00;
            C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(null, num3, 0, jA05), AbstractC165607oQ.A0s(num, 0, jA05), num, false, 2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2GD c2gd = C2GD.ABSOLUTE;
            C29X c29xA012 = C61692qy.A01(null, num2, c2gd, 1);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V3);
            c53eA0L.A1o(c28u);
            c53eA0L.A0a(f);
            c53eA0L.A0p(f);
            c53eA0L.A1R(drawable);
            AbstractC165627oS.A1E(c53eA0L, c2h4A0V3);
            AbstractC22353AkE.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA012);
            C29X c29xA0I = AbstractC165637oT.A0I(C61682qx.A00(C61692qy.A01(null, num2, c2gd, 1), num3, 0, jA05), 0.0d, 1);
            float f2 = f * 1.1f;
            C29X c29xA0N2 = AbstractC165637oT.A0N(c29xA0I, AbstractC165607oQ.A0s(num, 0, AbstractC22352AkD.A04(f2)), num, false, 2);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            C53E c53eA0L2 = AbstractC22353AkE.A0L(c2h4A0V4);
            c53eA0L2.A0a(f2);
            c53eA0L2.A0p(f);
            c53eA0L2.A1R(c23021Ava);
            AbstractC165627oS.A1E(c53eA0L2, c2h4A0V4);
            c1gbA0J = AbstractC165617oR.A0J(C2H5.A0Y(c41681s63, c2h4A0V4, c29xA0N2), c41681s62, c2h4A0V2, c29xA0N);
        }
        C29X c29xA0N3 = AbstractC165637oT.A0N(AbstractC22362AkN.A0I(C61672qw.A00(null, C0RG.A0N, ((BQC) c2jgA002.A00()).A02, 2), 5.0d, 0), AbstractC165607oQ.A0q(num2, ((BQC) c2jgA002.A00()).A01, 2), num, false, 2);
        C41681s6 c41681s64 = c2h4A0V.A00;
        AbstractC165627oS.A1H(c1gbA0J, c41681s64, AbstractC165627oS.A0V(c41681s64), c2h4A0V, c29xA0N3);
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0Y);
    }
}
