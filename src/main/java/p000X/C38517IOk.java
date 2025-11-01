package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.IOk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38517IOk extends C1H4 {
    public final NG9 A00;
    public final CardDetails A01;
    public final Boolean A02;

    public C38517IOk(NG9 ng9, CardDetails cardDetails, Boolean bool) {
        C18P.A1I(ng9, cardDetails);
        this.A00 = ng9;
        this.A01 = cardDetails;
        this.A02 = bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0270 A[PHI: r20
      0x0270: PHI (r20v1 java.lang.String) = (r20v0 java.lang.String), (r20v4 java.lang.String), (r20v4 java.lang.String) binds: [B:67:0x026c, B:27:0x0082, B:29:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA0Q;
        String str;
        String strA0P;
        String strA0r;
        int i;
        Integer num;
        int i2;
        C24750yX.A0G(c479229a, 0);
        CardDetails cardDetails = this.A01;
        C24750yX.A0G(cardDetails, 0);
        NEL nel = MIC.A00;
        MIC micA00 = NEL.A00(cardDetails.A07);
        if (micA00 == MIC.A0D) {
            micA00 = nel.A01(cardDetails.A0A);
        }
        boolean zA09 = NQ7.A09(cardDetails);
        boolean zA1Y = C18O.A1Y(cardDetails.A02, false);
        C41681s6 c41681s6 = c479229a.A06;
        String strA0Q2 = c41681s6.A0Q(R.string._name_removed__res_0x7f1400fb, micA00.humanReadableName, cardDetails.A0D);
        Integer num2 = cardDetails.A04;
        if (num2 == null || (num = cardDetails.A05) == null) {
            strA0Q = null;
        } else if (zA1Y) {
            strA0Q = c41681s6.A0P(R.string._name_removed__res_0x7f1401e4);
        } else {
            if (C18O.A1Y(this.A02, true)) {
                i2 = R.string._name_removed__res_0x7f1400ff;
                if (!zA09) {
                    i2 = R.string._name_removed__res_0x7f1400a7;
                }
            } else {
                i2 = R.string._name_removed__res_0x7f1400fd;
                if (!zA09) {
                    i2 = R.string._name_removed__res_0x7f1400fc;
                }
            }
            strA0Q = c41681s6.A0Q(i2, num2 == null ? "" : C18N.A0x(AbstractC47065Mbj.A00(), "%02d", Arrays.copyOf(new Object[]{num2}, 1)), C18N.A0x(AbstractC47065Mbj.A00(), "%02d", Arrays.copyOf(AnonymousClass001.A1Z(num.intValue() % 100), 1)));
        }
        Address address = cardDetails.A00;
        if (address != null) {
            String str2 = address.A05;
            str = str2;
            if (str2 == null || str.length() <= 0) {
                str = null;
                strA0P = null;
                if (address == null) {
                    strA0r = null;
                }
            } else {
                String str3 = address.A01;
                if (str3 == null || str3.length() <= 0) {
                    str3 = null;
                }
                String str4 = address.A04;
                if (str4 == null || str4.length() <= 0) {
                    str4 = null;
                }
                strA0P = C18O.A0j(", ", AbstractC93734aB.A1E(new String[]{str3, str4}), null);
            }
            String str5 = address.A07;
            if (str5 != null && str5.length() > 0) {
                if (str == null) {
                    strA0P = c41681s6.A0P(R.string._name_removed__res_0x7f140100);
                }
                strA0r = AbstractC93744aC.A0r(C18O.A0j(" ", AbstractC93734aB.A1E(new String[]{strA0P, str5}), null));
            }
        }
        NG9 ng9 = this.A00;
        switch (micA00.ordinal()) {
            case 0:
                i = C01892.payment_amex_40;
                break;
            case 1:
                i = C01892.payment_discover_40;
                break;
            case 2:
                i = C01892.payment_jcb_40;
                break;
            case 3:
                i = C01892.payment_mastercard_40;
                break;
            case 4:
            default:
                i = C01892.payment_generic_card_icon;
                break;
            case 5:
                i = C01892.payment_visa_40;
                break;
            case 6:
                i = C01892.payment_diners_club_40;
                break;
        }
        C49302Fg c49302FgA03 = AbstractC41926Jrr.A03(ng9, c41681s6, null, null, 0.0f, i, AbstractC22357AkI.A0A(), Double.doubleToRawLongBits(27.0d));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(c49302FgA03);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1G, 0, AbstractC165617oR.A05());
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        JV7 jv7 = ng9.A0G;
        Context context = jv7.A00;
        C41611rx c41611rx = C41601rw.A02;
        int iA02 = c41611rx.A02(context);
        Context context2 = jv7.A00;
        C41966Jsb c41966Jsb = C41922Jrn.A05;
        Typeface typefaceA01 = C41966Jsb.A01(context2, c41966Jsb, c41681s6);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, strA0Q2, 0, iA02);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, Float.floatToRawIntBits(15.0f) | 9221683186994511872L);
        AbstractC165647oU.A0t(typefaceA01, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        c2imA0Y.A2Y(AbstractC36436HSr.A0C(c2imA0Y, c41731sB, jA04));
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, false);
        arrayListA0t2.add(AbstractC165607oQ.A0i(null, c2imA0Y));
        int iA03 = (zA1Y || !zA09) ? c41611rx.A03(jv7.A00, EnumC41571rt.A0z) : JV7.A00(jv7, EnumC41571rt.A20);
        long jA042 = AbstractC22363AkO.A04(13.0f);
        Context context3 = jv7.A00;
        C41922Jrn c41922JrnA03 = c41966Jsb.A03(c41681s6);
        EnumC40022Iym enumC40022Iym = EnumC40022Iym.A08;
        Typeface typefaceA012 = AbstractC41982JtD.A01(context3, c41922JrnA03, enumC40022Iym);
        if (typefaceA012 == null) {
            typefaceA012 = Typeface.DEFAULT;
            C24750yX.A0D(typefaceA012);
        }
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s6, strA0Q, 0, iA03);
        AbstractC165627oS.A1M(c2imA0Y2, c41731sB, 0, jA042);
        AbstractC165647oU.A0t(typefaceA012, c2imA0Y2, c41731sB, jA04);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, false);
        c2imA0Y2.A2Y(AbstractC36436HSr.A0C(c2imA0Y2, c41731sB, jA04));
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, false);
        arrayListA0t2.add(AbstractC165607oQ.A0i(null, c2imA0Y2));
        if (C99424kh.A00(ng9.A0D, AbstractC99644l3.A06, true)) {
            if (str != null) {
                int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
                Typeface typefaceA013 = AbstractC41982JtD.A01(jv7.A00, c41966Jsb.A03(c41681s6), enumC40022Iym);
                if (typefaceA013 == null) {
                    typefaceA013 = Typeface.DEFAULT;
                    C24750yX.A0D(typefaceA013);
                }
                C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s6, str, 0, iA00);
                AbstractC165627oS.A1M(c2imA0Y3, c41731sB, 0, jA042);
                AbstractC165647oU.A0t(typefaceA013, c2imA0Y3, c41731sB, jA04);
                c2imA0Y3.A30(null);
                AbstractC165647oU.A18(c2imA0Y3, false);
                c2imA0Y3.A2Y(AbstractC36436HSr.A0C(c2imA0Y3, c41731sB, jA04));
                c2imA0Y3.A2Z(0.0f);
                AbstractC165637oT.A1I(c2imA0Y3, false);
                arrayListA0t2.add(AbstractC165607oQ.A0i(null, c2imA0Y3));
            }
            if (strA0r != null) {
                int iA002 = JV7.A00(jv7, EnumC41571rt.A20);
                Typeface typefaceA014 = AbstractC41982JtD.A01(jv7.A00, c41966Jsb.A03(c41681s6), enumC40022Iym);
                if (typefaceA014 == null) {
                    typefaceA014 = Typeface.DEFAULT;
                    C24750yX.A0D(typefaceA014);
                }
                C2IM c2imA0Y4 = AbstractC165637oT.A0Y(c41681s6, strA0r, 0, iA002);
                AbstractC165627oS.A1M(c2imA0Y4, c41731sB, 0, jA042);
                AbstractC165647oU.A0t(typefaceA014, c2imA0Y4, c41731sB, jA04);
                c2imA0Y4.A30(null);
                AbstractC165647oU.A18(c2imA0Y4, false);
                c2imA0Y4.A2Y(AbstractC36436HSr.A0C(c2imA0Y4, c41731sB, jA04));
                c2imA0Y4.A2Z(0.0f);
                AbstractC165637oT.A1I(c2imA0Y4, false);
                arrayListA0t2.add(AbstractC165607oQ.A0i(null, c2imA0Y4));
            }
        }
        C26T c26t = new C26T(null, null, null, null, null, arrayListA0t2, false);
        c29xA00.A01(c26t.A0J(), c41681s6);
        arrayListA0t.add(c26t);
        return new AnonymousClass271(null, null, null, null, null, arrayListA0t, false);
    }
}
