package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* renamed from: X.9OW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9OW extends C1H4 {
    public final InterfaceC21943Ad2 A00;
    public final C6Xc A01;
    public final FbUserSession A02;
    public final C1GB A03;

    @NeverInline
    public C9OW(FbUserSession fbUserSession, C1GB c1gb, InterfaceC21943Ad2 interfaceC21943Ad2, C6Xc c6Xc) {
        this.A02 = fbUserSession;
        this.A00 = interfaceC21943Ad2;
        this.A03 = c1gb;
        this.A01 = c6Xc;
    }

    public static final C2IK A05(InterfaceC881248q interfaceC881248q, String str, boolean z, boolean z2) {
        long jA0A = AbstractC165637oT.A0A(10.0f);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        int iA03 = C41601rw.A02.A03(c41681s6AgU.A0C, z ? EnumC41571rt.A0T : EnumC41571rt.A01);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6AgU, str, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(iA03);
        AbstractC165627oS.A1M(c2imA0h, interfaceC881248q.BAl(), z2 ? 1 : 0, jA0A);
        AbstractC165647oU.A0s(typeface, c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A18(c2imA0h, false);
        AbstractC165637oT.A1H(c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A2S();
        AbstractC165637oT.A1I(c2imA0h, false);
        return AbstractC165607oQ.A0i(null, c2imA0h);
    }

    public static final C184658mL A06(C9OW c9ow) {
        C184638mJ c184638mJ;
        C184658mL c184658mL;
        C6Xc c6Xc = c9ow.A01;
        String strBLr = c9ow.A00.BLr();
        C24750yX.A0G(strBLr, 0);
        C135566Xe c135566Xe = c6Xc.A03;
        synchronized (c135566Xe) {
            c184638mJ = (C184638mJ) c135566Xe.A09.get(strBLr);
        }
        if (c184638mJ != null) {
            return c184638mJ.A01;
        }
        synchronized (c6Xc) {
            synchronized (c135566Xe) {
                C1518478p c1518478p = (C1518478p) c135566Xe.A0D.get(strBLr);
                c184658mL = c1518478p != null ? c1518478p.A01 : null;
            }
        }
        return c184658mL;
    }

    public static void A07(C2H4 c2h4, String str, List list) {
        c2h4.A00(A05(c2h4, str, false, true));
        String strA01 = AbstractC184648mK.A01(list);
        C184678mN c184678mN = (C184678mN) AbstractC12100Xa.A0X(list);
        boolean z = false;
        if (c184678mN != null && c184678mN.A00 == -1) {
            z = true;
        }
        c2h4.A00(A05(c2h4, strA01, z, false));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0F;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22450Alq(this, 19));
        Object objA00 = c2jgA00.A00();
        Object objA002 = C2J4.A00(c479229a, new C22450Alq(this, 18), new Object[]{objA00});
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AXT.A00);
        InterfaceC21943Ad2 interfaceC21943Ad2 = this.A00;
        C1GB c1gb = this.A03;
        C2JI.A00(c479229a, new L8D(24, c1075453gA00, c2jgA00, this), new Object[]{objA00, interfaceC21943Ad2, c1gb, this.A01});
        C41681s6 c41681s6 = c479229a.A06;
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
        C1287564u c1287564u = new C1287564u(c41681s6);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564u.A07(anonymousClass277, 1.0f);
        Context context = c41681s6.A0C;
        EnumC41571rt enumC41571rt = EnumC41571rt.A0j;
        C41611rx c41611rx = C41601rw.A02;
        c1287564u.A08(anonymousClass277, c41611rx.A03(context, enumC41571rt));
        c2goA0e.A1U(c1287564u.A01());
        c2goA0e.A1R(AbstractC165607oQ.A0f(c41611rx.A03(context, EnumC41571rt.A0v)));
        C2GM c2gmA2N = c2goA0e.A2N();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c2gmA2N);
        String strBLr = interfaceC21943Ad2.BLr();
        C184658mL c184658mL = (C184658mL) c2jgA00.A00();
        int length = strBLr.length();
        if (length == 0) {
            c26tA0F = C2H5.A00(c2h4A0V.A00);
        } else {
            C29Y c29y = C29X.A02;
            C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C29X c29xA0T = AbstractC165637oT.A0T(c29xA01, C0RG.A00, AbstractC165607oQ.A0f(c41611rx.A03(c41681s62.A0C, EnumC41571rt.A0N)));
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            if (length > 12) {
                length = 12;
            }
            c2h4A0V2.A00(A05(c2h4A0V2, AbstractC10760Rg.A0Z("Id: ", C24750yX.A05(strBLr, 0, length)), true, false));
            if (objA002 != null) {
                c2h4A0V2.A00(A05(c2h4A0V2, "V2 API", false, false));
            }
            if (c184658mL != null) {
                List list = c184658mL.A07;
                if (!list.isEmpty()) {
                    A07(c2h4A0V2, "t_0: ", list);
                }
                List list2 = c184658mL.A02;
                if (!list2.isEmpty()) {
                    A07(c2h4A0V2, "t_50: ", list2);
                }
                List list3 = c184658mL.A04;
                if (!list3.isEmpty()) {
                    A07(c2h4A0V2, "t_100: ", list3);
                }
                List list4 = c184658mL.A03;
                if (!list4.isEmpty()) {
                    A07(c2h4A0V2, "t_50c: ", list4);
                }
                List list5 = c184658mL.A05;
                if (!list5.isEmpty()) {
                    A07(c2h4A0V2, "t_100c: ", list5);
                }
                long j = c184658mL.A00;
                if (j != -1) {
                    String str = new SimpleDateFormat("mm:ss.SSS", Locale.ENGLISH).format(new Date(j));
                    C24750yX.A0C(str);
                    c2h4A0V2.A00(A05(c2h4A0V2, AbstractC10760Rg.A0Z("full impression: ", str), false, false));
                }
            }
            c26tA0F = C2H5.A0F(c41681s62, c2h4A0V2, c29xA0T);
        }
        return AbstractC165617oR.A0H(c26tA0F, c41681s6, c2h4A0V);
    }
}
