package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196429Nl extends C1H4 {
    public static final CallerContext A09 = CallerContext.A0B("CommunityHighlightsModuleGalleryItemMultiImageStackContentsComponent");
    public static final List A0A = AbstractC16250gj.A1H(new C190468y2(0.0f, 0.0f, 0.0f, 0), new C190468y2(10.0f, -0.07f, 0.05f, 0), new C190468y2(-6.0f, -0.07f, -0.05f, 0));
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public Integer A04;
    public Long A05;
    public String A06;
    public String A07;
    public List A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        float f2;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A02;
        int iA01 = C09670Ly.A01(this.A01 * 0.6254441f);
        int iA012 = C09670Ly.A01(this.A00 * 0.58163095f);
        List listA0p = AbstractC12100Xa.A0p(this.A08, 3);
        int size = listA0p.size();
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
        int i = 0;
        for (Object obj : listA0p) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            String str = ((C46116Lqj) obj).A02;
            C190468y2 c190468y2 = (C190468y2) ((size == 2 && i == 1) ? AbstractC12100Xa.A0a(A0A, 2) : AbstractC12100Xa.A0a(A0A, i));
            if (c190468y2 != null) {
                f = c190468y2.A00;
                f2 = c190468y2.A02;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float f3 = f2 * iA012;
            float f4 = (c190468y2 != null ? c190468y2.A01 : 0.0f) * iA01;
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A00;
            Integer num2 = C0RG.A0C;
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61692qy.A01(C61672qw.A00(C61682qx.A00(C61682qx.A00(null, num, 0, iA01 | 9221401712017801216L), num2, 0, iA012 | 9221401712017801216L), C0RG.A01, f, 2), C0RG.A0Y, C2GD.ABSOLUTE, 1), num2, 1, ((int) f4) | 9221401712017801216L), C0RG.A0N, 1, ((int) f3) | 9221401712017801216L);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C53E c53eA06 = C53C.A06(c2h4A0V.A00);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c53eA06.A2P(uriA04);
            C53G c53gA0P = AbstractC165627oS.A0P();
            AbstractC165607oQ.A1J(c53gA0P, AbstractC165637oT.A05(c2h4A0V, 18.0d));
            c53gA0P.A03(this.A03.Aoq());
            c53gA0P.A0M = true;
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c53eA06.A2T(A09);
            AbstractC165617oR.A1A(c53eA06);
            c53eA06.A2H(false);
            AbstractC165627oS.A1E(c53eA06, c2h4A0V);
            arrayListA1R.add(C2H5.A0Y(c41681s6, c2h4A0V, c29xA00));
            i = i2;
        }
        C29Y c29y2 = C29X.A02;
        Integer num3 = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num3, 1.0f, 1));
        Integer num4 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA0d, num4, 1.0f, 1);
        Integer num5 = C0RG.A00;
        C29X c29xA0Q = AbstractC165647oU.A0Q(c29xA002, num5, num3, 100.0f, 0);
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, num5, 0, iA01 | 9221401712017801216L), num4, 0, iA012 | 9221401712017801216L), C0RG.A0Y, C2GD.RELATIVE, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        while (true) {
            size--;
            if (-1 >= size) {
                c2h4A0V2.A00(C2H5.A0Y(c41681s63, c2h4A0V3, c29xA01));
                AnonymousClass271 anonymousClass271A0h = C2H5.A0h(c41681s62, c2h4A0V2, c29xA0Q, c28u);
                MigColorScheme migColorScheme = this.A03;
                String str2 = this.A07;
                String str3 = this.A06;
                Integer num6 = this.A04;
                Long l = this.A05;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(migColorScheme, 3);
                C196019Lw c196019Lw = new C196019Lw();
                c196019Lw.A00 = fbUserSession;
                c196019Lw.A01 = anonymousClass271A0h;
                c196019Lw.A02 = migColorScheme;
                c196019Lw.A06 = str2;
                c196019Lw.A05 = str3;
                c196019Lw.A03 = num6;
                c196019Lw.A04 = l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c196019Lw;
            }
            c2h4A0V3.A00((C1GB) arrayListA1R.get(size));
        }
    }
}
