package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class Bs6 extends C1H4 {
    public C2ON A00;
    public FbUserSession A01;
    public C45441zC A02;
    public D8F A03;
    public MigColorScheme A04;
    public String A05;
    public List A06;
    public List A07;
    public Function0 A08;
    public Function1 A09;
    public boolean A0A;
    public boolean A0B;
    public static final int[] A0E = {Color.parseColor("#ECF5FF"), Color.parseColor("#F7F2FF"), Color.parseColor("#FFF0FA")};
    public static final int[] A0D = AbstractC22363AkO.A1b();
    public static final int[] A0C = {Color.parseColor("#02165E"), Color.parseColor("#350152"), Color.parseColor("#410036")};

    public static final int[] A05(int i, int i2, int i3, boolean z) {
        int[] iArr = z ? A0C : A0E;
        if (i3 < 3 || i < 0 || i2 < 0) {
            return iArr;
        }
        double d = i3 / 3.0d;
        int i4 = (int) (i / d);
        if (i4 > 2) {
            i4 = 2;
        }
        int i5 = (int) (i2 / d);
        if (i5 > 2) {
            i5 = 2;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (i4 <= i5) {
            while (true) {
                AnonymousClass001.A1J(arrayListA0t, iArr[i4]);
                if (i4 == i5) {
                    break;
                }
                i4++;
            }
        }
        return AbstractC12100Xa.A18(arrayListA0t);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C62O c62o;
        C24750yX.A0G(c479229a, 0);
        List list = this.A07;
        if (list != null && !list.isEmpty() && !this.A0A) {
            D8F d8f = this.A03;
            long jA0A = AbstractC22360AkL.A0A(this.A05);
            C2ON c2on = this.A00;
            String strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AbstractC12100Xa.A0j(list), null);
            C24750yX.A0G(strA0j, 2);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
            if (c62112rgA0A.isSampled()) {
                AbstractC22361AkM.A1A(c62112rgA0A, "remix_creation_screen_suggestion_pills_shown", jA0A);
                c62112rgA0A.A5q(c2on, "entrypoint");
                AbstractC22363AkO.A1G(c62112rgA0A, "suggestion_texts", strA0j);
            }
        }
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(50.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(AbstractC22359AkK.A06()), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)));
        int i = 0;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        C0CN c0cn = new C0CN();
        C0CN c0cn2 = new C0CN();
        C0CN c0cn3 = new C0CN();
        c0cn3.element = 36;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list != null) {
            Iterator it = AbstractC12100Xa.A11(list).iterator();
            while (it.hasNext()) {
                C0BU c0bu = (C0BU) it.next();
                int i2 = c0bu.A00;
                String str = (String) c0bu.A01;
                if (str != null) {
                    arrayListA0t.add(new C22795Arn(null, null, null, String.valueOf(i), str, "", null, null, new C29716Dx9(this, str, i2, 0), E1L.A00, 0, 0));
                    i++;
                }
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            C22795Arn c22795Arn = (C22795Arn) it2.next();
            int i3 = c0cn3.element;
            int iMeasureText = (int) new TextPaint().measureText(c22795Arn.A09);
            if (iMeasureText > 150) {
                iMeasureText = MapboxConstants.ANIMATION_DURATION_SHORT;
            }
            c0cn3.element = i3 + iMeasureText;
        }
        c0cn2.element = 36;
        int[] iArrA05 = A05(c0cn.element, 36, c0cn3.element, this.A0B);
        c0cn.element = c0cn2.element;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        boolean z2 = this.A0A;
        if (!z2) {
            D8F d8f2 = this.A03;
            long jA0A2 = AbstractC22360AkL.A0A(this.A05);
            C2ON c2on2 = this.A00;
            C56332fO c56332fOA01 = D8F.A01(d8f2);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22352AkD.A1B(c56332fOA01, "remix_creation_screen_randomize_button_shown");
                AbstractC22361AkM.A14(c2on2, c56332fOA01, Long.valueOf(jA0A2));
            }
        }
        long jA07 = AbstractC22357AkI.A07();
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, num, 0, jA07), C0RG.A00, 0, jA07);
        C41681s6 c41681s62 = anonymousClass655A0Y.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (iArrA05.length == 1) {
            c62o = AbstractC22353AkE.A0T();
            c62o.setColor(iArrA05[0]);
        } else {
            c62o = new C62O(GradientDrawable.Orientation.LEFT_RIGHT, iArrA05);
        }
        c62o.setShape(1);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c62o, c41681s63, 0);
        c49312FhA0g.A0a(48.0f);
        c49312FhA0g.A0p(48.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2a;
        MigColorScheme migColorScheme = this.A04;
        C49312Fh c49312FhA0g2 = AbstractC165607oQ.A0g(c45761zkA0O.A0A(enumC34131dQ, z2 ? migColorScheme.Ak7() : migColorScheme.B7P()), c41681s63, 0);
        c49312FhA0g2.A0R();
        c49312FhA0g2.A0a(36.0f);
        c49312FhA0g2.A2M(!this.A0A);
        c49312FhA0g2.A0p(36.0f);
        c49312FhA0g2.A0v(6.0f);
        c49312FhA0g2.A0G();
        AbstractC165617oR.A1L(c49312FhA0g2, C29962E3d.A00(this, 15));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g2);
        AnonymousClass655.A00(C2H5.A0F(c41681s62, c2h4A0V, c29xA002), anonymousClass655A0Y, null, false);
        if (this.A0A) {
            AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A0m(new C066307b(1, 4)), C29778DyL.A00, C22602AoL.A01(this, 20));
        } else {
            AnonymousClass655.A02(anonymousClass655A0Y, arrayListA0t, C29779DyM.A00, new E49(7, c0cn2, c0cn3, this, c0cn));
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA00, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
