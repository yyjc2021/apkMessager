package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ln */
/* loaded from: classes5.dex */
public final class C195929Ln extends C1H4 {
    public float A00;
    public Uri A01;
    public FbUserSession A02;
    public C1GB A03;
    public C28u A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C49312Fh c49312FhA05;
        AbstractC23022Avb cgc;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(68570);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZD.A00);
        Object objA00 = c2jgA00.A00();
        Object objA002 = C2J4.A00(c479229a, new C187438rn(47, c2jgA00, objA00), new Object[]{objA00});
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, c2gd, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(130.0d);
        C49302Fg c49302FgA2N = null;
        C29X c29xA0I = AbstractC165637oT.A0I(C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A00, 0, jDoubleToRawLongBits), C0RG.A0C, 0, jDoubleToRawLongBits), -13.0d, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A05;
        AbstractC165627oS.A1I(new C9O0(str, this.A01), c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        C26T c26tA0O = C2H5.A0O(c41681s6, c2h4A0V, null, enumC49622Gn);
        C2JI.A00(c479229a, new C187348rc(44, objA002, c273418wA00, this), new Object[]{str, objA002});
        C28u c28u = this.A04;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        C6X7 c6x7 = (C6X7) C272118f.A01(65813);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V4.A00(c26tA0O);
        int iOrdinal = ((EnumC39777Iuk) c2jgA00.A00()).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                c49312FhA05 = C49302Fg.A05(c2h4A0V4.A00, 0);
                Context contextA00 = AbstractC480329m.A00(c2h4A0V4);
                float f = this.A00;
                C24750yX.A0G(c6x7, 1);
                CGA cga = new CGA();
                cga.A00 = f;
                cga.A0D = true;
                cga.A02 = C0CS.A00(contextA00, 125.0f);
                c6x7.A02(new C22611AoV(cga, 16), new C6XB[]{C6XB.A0C, C6XB.A0A, C6XB.A0B, C6XB.A09, C6XB.A07, C6XB.A08});
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                cgc = cga;
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                c49312FhA05 = C49302Fg.A05(c2h4A0V4.A00, 0);
                cgc = new CGC(AbstractC480329m.A00(c2h4A0V4), c6x7, this.A00);
            }
            AbstractC165627oS.A1B(cgc, c49312FhA05, c2gd);
            c49302FgA2N = c49312FhA05.A2N();
        }
        c2h4A0V4.A00(c49302FgA2N);
        AbstractC165627oS.A1G(this.A03, c41681s63, c2h4A0V4, c2h4A0V3);
        return C2H5.A0P(c41681s6, c2h4A0V3, c28u);
    }
}
