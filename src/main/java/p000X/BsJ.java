package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextPaint;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class BsJ extends C1H4 {
    public final int A00;
    public final int A01;
    public final LifecycleOwner A02;
    public final C45441zC A03;
    public final EnumC25960CLg A04;
    public final BSa A05;
    public final AbstractC27651CzM A06;
    public final MigColorScheme A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final List A0D;
    public final Function0 A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final int A0K;
    public final int A0L;
    public final FbUserSession A0M;
    public static final int[] A0Q = AbstractC22363AkO.A1b();
    public static final int[] A0P = {Color.parseColor("#ECF5FF"), Color.parseColor("#F7F2FF"), Color.parseColor("#FFF0FA")};
    public static final int[] A0O = {-16640418, -13303470, -12517322};
    public static final CallerContext A0N = CallerContext.A0B("UgcCreationTextInputComponent");

    public BsJ(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, C45441zC c45441zC, EnumC25960CLg enumC25960CLg, BSa bSa, AbstractC27651CzM abstractC27651CzM, MigColorScheme migColorScheme, String str, String str2, String str3, String str4, String str5, List list, Function0 function0, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(str5, 14);
        C24750yX.A0G(c45441zC, 17);
        this.A0M = fbUserSession;
        this.A07 = migColorScheme;
        this.A06 = abstractC27651CzM;
        this.A05 = bSa;
        this.A0C = str;
        this.A0B = str2;
        this.A09 = str3;
        this.A0A = str4;
        this.A00 = i;
        this.A01 = i2;
        this.A0E = function0;
        this.A0D = list;
        this.A04 = enumC25960CLg;
        this.A08 = str5;
        this.A0K = i3;
        this.A0L = i4;
        this.A03 = c45441zC;
        this.A0H = z;
        this.A02 = lifecycleOwner;
        this.A0G = z2;
        this.A0I = z3;
        this.A0F = z4;
        this.A0J = z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02e5  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA03;
        C1GB c25154BrL;
        AnonymousClass271 anonymousClass271A0a;
        C120995n2 c120995n2;
        C62O c62o;
        int iMeasureText;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29166DoD.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29165DoC.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29167DoE.A00);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29164DoB.A00, new Object[0]);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29168DoF.A00);
        C2JI.A00(c479229a, new L8D(34, c57162hE, c479229a, this), new Object[]{this.A09});
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A07;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A0M;
        if (this.A0F) {
            int i = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V, 2132018412);
            DBA.A06(dbaA02, c2h4A0V, 2132018413);
            dbaA02.A02 = migColorScheme;
            c93954aZA03 = DBA.A03(dbaA02, this, 8);
        } else {
            c93954aZA03 = null;
        }
        boolean z = this.A0J;
        String strA08 = z ? AbstractC480029j.A08(c2h4A0V, 2132018350) : this.A0C;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2b(z);
        c93934aXA0f.A2X(strA08);
        c93934aXA0f.A2V(new C28262DSi(this.A0E, 3));
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA0f, c93954aZA03);
        int i2 = this.A0K;
        int i3 = this.A0L;
        c2h4A0V.A00(z ? AbstractC165607oQ.A0Y(new IRP(null, EnumC39899Iwi.A05, null, EnumC39917Ix0.A04, EnumC39943IxQ.A03, this.A0C, i3, i2, false), c41681s62, AbstractC165627oS.A0V(c41681s62), AbstractC22362AkN.A0G(null, 7.0d, 0)) : null);
        BSa bSa = this.A05;
        if (bSa == null) {
            anonymousClass271A0a = null;
        } else if (!AbstractC18130li.A0Q(AbstractC22352AkD.A0j(c2jgA002))) {
            boolean z2 = bSa.A09 ? false : true;
            AbstractC22355AkG.A1P(c2jgA00, z2);
            String str = bSa.A07;
            Uri uriA04 = str != null ? C0C4.A04(str) : null;
            InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
            InterfaceC162197iL interfaceC162197iLA01 = uriA04 != null ? C5LL.A01(uriA04, null) : AbstractC22360AkL.A0M(migColorScheme.B7V());
            C29X c29xA0I = AbstractC22363AkO.A0I(AbstractC22363AkO.A0O(C61692qy.A01(null, num, C28u.CENTER, 1), num, 120.0d, 0), EnumC45451zD.A03, 0);
            C53F c53fA0E = AbstractC22363AkO.A0E(interfaceC84623wX);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            if (bSa.A09) {
                c25154BrL = new C25154BrL(this.A03, 24.0f, 120.0f, migColorScheme.B7V());
            } else {
                C53E c53eA0L = AbstractC22360AkL.A0L(c53fA0E, interfaceC162197iLA01, c2h4A0V2);
                c53eA0L.A0V(1.0f);
                c53eA0L.A2T(A0N);
                c53eA0L.A0b(100.0f);
                c25154BrL = AbstractC22352AkD.A0F(c53eA0L);
                C24750yX.A0F(c25154BrL);
            }
            c2h4A0V2.A00(c25154BrL);
            anonymousClass271A0a = C2H5.A0a(c41681s62, c2h4A0V2, c29xA0I);
        }
        c2h4A0V.A00(anonymousClass271A0a);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        c2heA0n.A0q(100.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C18O.A13(c2heA0n, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c2heA0n, enumC45451zD, anonymousClass2772);
        c2heA0n.A2q(this.A0B);
        c2heA0n.A2a();
        c2heA0n.A2D(true);
        c2heA0n.A2U();
        c2heA0n.A2Q();
        c2heA0n.A2R();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s62);
        AbstractC165617oR.A1J(c24073BZuA06, enumC45451zD, anonymousClass2772);
        AbstractC93744aC.A1E(c24073BZuA06, EnumC45451zD.A07);
        AbstractC165617oR.A1G(c24073BZuA06, EnumC45451zD.A04);
        C24073BZu.A08(c24073BZuA06);
        C24073BZu.A0B(c24073BZuA06, new C22419AlJ(9, this, c2jgA00, c2jgA002, c2jgA003, c2h4A0V));
        AbstractC22355AkG.A1H(c24073BZuA06, C22403Al3.A02(c2h4A0V, c57162hE, 28));
        String str2 = this.A0A;
        c24073BZuA06.A2Z(str2);
        c24073BZuA06.A1c(AbstractC165607oQ.A0b(new C29972E3n(44, c2h4A0V, c57162hE, this)));
        c24073BZuA06.A2B(str2);
        c24073BZuA06.A2X(migColorScheme);
        c24073BZuA06.A1m(c57162hE);
        C24073BZu.A09(c24073BZuA06, this.A00);
        c24073BZuA06.A2Q(15);
        c24073BZuA06.A2R(this.A01);
        C24073BZu.A07(c2h4A0V, c24073BZuA06);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = this.A0D;
        if (list != null) {
            Iterator it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                String str3 = ((C23962BSz) it.next()).A00;
                if (str3 != null) {
                    arrayListA0t.add(new C22795Arn(null, null, null, String.valueOf(i4), str3, "", null, null, new C22419AlJ(10, this, c57162hE, c41681s62, c2jgA004, c2jgA003), E1L.A00, 0, 0));
                }
                i4++;
            }
        }
        boolean zA1X = C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0U, fbUserSession), 72341650290449801L);
        boolean zA1X2 = C18N.A1X(AbstractC22353AkE.A0i(c34781eiA0U), 72341650290515338L);
        boolean zA1X3 = C18N.A1X(AbstractC22353AkE.A0i(c34781eiA0U), 72341650290711947L);
        boolean z3 = this.A0H;
        if ((z3 || !arrayListA0t.isEmpty()) && (!this.A0I || AbstractC18130li.A0Q(AbstractC22352AkD.A0j(c2jgA002)))) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(50.0d);
            Integer num3 = C0RG.A0C;
            C29X c29xA003 = C61682qx.A00(null, num3, 0, jDoubleToRawLongBits);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
            C29X c29xA0I2 = AbstractC22363AkO.A0I(c29xA003, enumC45451zD2, 0);
            C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)));
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z4 = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            C0CN c0cn = new C0CN();
            C0CN c0cn2 = new C0CN();
            C0CN c0cn3 = new C0CN();
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                C22795Arn c22795Arn = (C22795Arn) it2.next();
                int i5 = c0cn3.element;
                String str4 = c22795Arn.A09;
                if (!zA1X3 || str4 == null || str4.length() == 0) {
                    iMeasureText = 0;
                } else {
                    iMeasureText = (int) new TextPaint().measureText(str4);
                    if (iMeasureText > 250) {
                        iMeasureText = 250;
                    }
                }
                c0cn3.element = i5 + iMeasureText;
            }
            if (zA1X2 && this.A04 == EnumC25960CLg.A09) {
                c0cn3.element += 36;
                c0cn2.element = 36;
                int[] iArrA00 = AbstractC26251CaM.A00(migColorScheme, c0cn.element, 36, c0cn3.element, this.A0G, zA1X3);
                c0cn.element = c0cn2.element;
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                long jA07 = AbstractC22357AkI.A07();
                C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA07), num, 0, jA07);
                C41681s6 c41681s63 = anonymousClass655A0Y.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                if (z3) {
                    c62o = AbstractC22353AkE.A0T();
                    c62o.setColor(migColorScheme.Ak5());
                } else if (iArrA00.length == 1) {
                    c62o = AbstractC22353AkE.A0T();
                    c62o.setColor(iArrA00[0]);
                } else {
                    c62o = new C62O(GradientDrawable.Orientation.LEFT_RIGHT, iArrA00);
                }
                c62o.setShape(1);
                C41681s6 c41681s64 = c2h4A0V3.A00;
                C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c62o, c41681s64, 0);
                c49312FhA0g.A0a(48.0f);
                c49312FhA0g.A0p(48.0f);
                AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0g);
                C49312Fh c49312FhA0g2 = AbstractC165607oQ.A0g(c45761zkA0O.A0A(EnumC34131dQ.A2a, z3 ? migColorScheme.Ak7() : migColorScheme.B7P()), c41681s64, 0);
                c49312FhA0g2.A0R();
                AbstractC22357AkI.A1E(c49312FhA0g2);
                c49312FhA0g2.A1s(anonymousClass277, 6.0f);
                c49312FhA0g2.A0G();
                AbstractC165617oR.A1L(c49312FhA0g2, C29967E3i.A00(this, 17));
                AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0g2);
                AnonymousClass655.A00(C2H5.A0F(c41681s63, c2h4A0V3, c29xA004), anonymousClass655A0Y, null, false);
            }
            if (!z3) {
                AnonymousClass655.A02(anonymousClass655A0Y, arrayListA0t, Dy6.A00, new E4I(0, c2jgA004, c0cn2, this, c0cn, c0cn3, fbUserSession, zA1X3));
            } else if (zA1X) {
                AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A0m(new C066307b(1, 3)), Dy5.A00, C22602AoL.A01(this, 10));
            }
            c120995n2 = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0I2, null, AnonymousClass657.A08(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z4), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        } else {
            c120995n2 = null;
        }
        c2h4A0V.A00(c120995n2);
        if (this.A0I && !AbstractC18130li.A0Q(AbstractC22352AkD.A0j(c2jgA002))) {
            C29X c29xA0I3 = AbstractC165637oT.A0I(AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0q(num, 100.0f, 0)), 0.0d, 1);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            boolean zA1X4 = C18N.A1X(C1CO.A03(), 72340890082809984L);
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
            DS3 ds3 = new DS3(c2jgA002, this, 4);
            if (i2 == i3) {
                int i6 = zA1X4 ? 2132018414 : 2132018412;
                AbstractC165627oS.A1I(new C25098BqR(AbstractC22360AkL.A0U(AbstractC165637oT.A0T(null, C0RG.A0F, c2jgA00.A00()), num2, 1), C29V.A0B, ds3, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V4, i6), null, null, null, zA1Y), c41681s62, c2h4A0V4, c2h4A0V, c29xA0I3);
            }
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA002);
    }
}
