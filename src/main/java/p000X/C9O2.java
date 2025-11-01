package p000X;

import android.content.Context;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* renamed from: X.9O2 */
/* loaded from: classes5.dex */
public final class C9O2 extends C1H4 {
    public MigColorScheme A00;
    public C166127pQ A01;
    public List A02;

    public static final String A05(int i) {
        double d = i / 100.0d;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
        numberInstance.setGroupingUsed(true);
        int i2 = i % 100 == 0 ? 0 : 2;
        numberInstance.setMaximumFractionDigits(i2);
        numberInstance.setMinimumFractionDigits(i2);
        String str = numberInstance.format(d);
        C24750yX.A0F(str);
        return str;
    }

    public static final String A06(Context context, long j) {
        try {
            Date date = new Date(j);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(6, 7);
            String str = DateFormat.getDateInstance(2, Locale.getDefault()).format(calendar.getTime());
            C24750yX.A0F(str);
            return str;
        } catch (Exception unused) {
            String string = context.getString(2132029965, AnonymousClass001.A1Z(7));
            C24750yX.A0F(string);
            return string;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01ab, code lost:
    
        if (r1 != false) goto L149;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01eb  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        CharSequence charSequenceA05;
        String str;
        String str2;
        int i;
        String strA06;
        int i2;
        int i3;
        String strA0f;
        String str3;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, AbstractC165617oR.A04());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C166127pQ c166127pQ = this.A01;
        Integer num = c166127pQ.A05;
        int i4 = c166127pQ.A00;
        String str4 = c166127pQ.A06;
        EnumC56806SWo enumC56806SWo = c166127pQ.A08 ? c166127pQ.A02 : c166127pQ.A03;
        C24750yX.A0G(num, zA1b ? 1 : 0);
        int iIntValue = num.intValue();
        if (iIntValue == 5 || iIntValue == 7 || iIntValue == 11) {
            String strA05 = A05(i4);
            SpannableString spannableString = new SpannableString(strA05);
            spannableString.setSpan(new C37188Hk6(), zA1b ? 1 : 0, strA05.length(), 33);
            charSequenceA05 = spannableString;
        } else {
            charSequenceA05 = A05(i4);
        }
        if (enumC56806SWo == null) {
            str = "#F0F2F9";
        } else {
            int iOrdinal = enumC56806SWo.ordinal();
            if (iOrdinal == 1) {
                str = "#002991";
            } else if (iOrdinal == 2) {
                str = "#008CFF";
            }
        }
        int color = Color.parseColor(str);
        if (enumC56806SWo == null) {
            str2 = (iIntValue == 5 || iIntValue == 7 || iIntValue == 11) ? "#BBBBBB" : "#000000";
        } else {
            int iOrdinal2 = enumC56806SWo.ordinal();
            if (iOrdinal2 == 1) {
                str2 = "#009CDE";
            } else if (iOrdinal2 == 2) {
                str2 = "#FFFFFF";
            }
        }
        int color2 = Color.parseColor(str2);
        C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165637oT.A0T(null, C0RG.A00, AbstractC165607oQ.A0f(color)), AbstractC165607oQ.A0r(zA1b ? 1 : 0, AbstractC165627oS.A0B()), zA1b ? 1 : 0, AbstractC165627oS.A0D());
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, AbstractC165617oR.A06()), C0RG.A05, zA1b ? 1 : 0, Double.doubleToRawLongBits(3.0d));
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C2HW c2hwA05 = C2HO.A05(c2h4A0V4.A00);
        C2I4 c2i4 = C2I4.A02;
        C2HO c2ho = c2hwA05.A01;
        c2ho.A0N = c2i4;
        c2hwA05.A2Q(str4);
        c2hwA05.A2P(color2);
        c2ho.A03 = 26.0f;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        c2ho.A0H = alignment;
        AbstractC165627oS.A1I(c2hwA05.A2N(), c41681s64, c2h4A0V4, c2h4A0V3, c29xA002);
        C2HW c2hwA052 = C2HO.A05(c41681s64);
        C2HO c2ho2 = c2hwA052.A01;
        c2ho2.A0N = c2i4;
        c2hwA052.A2Q(charSequenceA05);
        c2hwA052.A2P(color2);
        c2ho2.A03 = 68.0f;
        c2ho2.A0H = alignment;
        c2h4A0V3.A00(c2hwA052.A2N());
        c2h4A0V.A00(AbstractC165607oQ.A0Z(C2H5.A0j(c41681s63, c2h4A0V3, null, c28u), c41681s62, c2h4A0V2, c29xA0L));
        List list = this.A02;
        Context contextA00 = C41681s6.A00(c41681s62);
        String str5 = c166127pQ.A06;
        String strA052 = A05(c166127pQ.A00);
        EnumC198299Yk enumC198299Yk = c166127pQ.A04;
        boolean z = c166127pQ.A08;
        EnumC198299Yk enumC198299Yk2 = EnumC198299Yk.PAYMENT;
        if (z) {
            i = 2132029980;
            if (enumC198299Yk == enumC198299Yk2) {
                i = 2132029975;
            }
        } else {
            i = 2132029979;
            if (enumC198299Yk == enumC198299Yk2) {
                i = 2132029973;
            }
        }
        String strA0s = AbstractC165617oR.A0s(contextA00, str5, strA052, i);
        C24750yX.A0F(strA0s);
        Integer num2 = c166127pQ.A05;
        boolean zA1W = C18O.A1W(c166127pQ.A04, enumC198299Yk2);
        boolean z2 = c166127pQ.A08;
        switch (num2.intValue()) {
            case 0:
            case 4:
                i3 = 2132029978;
                if (zA1W) {
                    i3 = 2132029972;
                }
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        str3 = "yellow";
                        break;
                    case 5:
                    case 6:
                    case 8:
                    case 11:
                        str3 = "gray";
                        break;
                    case 7:
                    case 9:
                        str3 = "red";
                        break;
                    case 10:
                        str3 = "green";
                        break;
                    default:
                        throw C18N.A16();
                }
                String strA0Z = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A05.A2R(this.A00);
                AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
                anonymousClass835.A0P = strA0s;
                anonymousClass835.A0D = C29V.A09;
                anonymousClass835.A0E = C29T.A03;
                anonymousClass835.A0O = strA0f;
                anonymousClass835.A0C = C29V.A0B;
                anonymousClass835.A03 = 1;
                anonymousClass835.A0S = strA0Z;
                anonymousClass835.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A05.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 1:
            case 2:
                if (!z2) {
                    if (zA1W) {
                        strA06 = A06(contextA00, c166127pQ.A01);
                        i2 = 2132029961;
                    } else {
                        strA06 = A06(contextA00, c166127pQ.A01);
                        i2 = 2132029967;
                    }
                    strA0f = C18O.A0f(contextA00, strA06, i2);
                    C24750yX.A0C(strA0f);
                    switch (c166127pQ.A05.intValue()) {
                    }
                    String strA0Z2 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                    AnonymousClass837 anonymousClass837A052 = AnonymousClass835.A05(c41681s62);
                    anonymousClass837A052.A2R(this.A00);
                    AnonymousClass835 anonymousClass8352 = anonymousClass837A052.A01;
                    anonymousClass8352.A0P = strA0s;
                    anonymousClass8352.A0D = C29V.A09;
                    anonymousClass8352.A0E = C29T.A03;
                    anonymousClass8352.A0O = strA0f;
                    anonymousClass8352.A0C = C29V.A0B;
                    anonymousClass8352.A03 = 1;
                    anonymousClass8352.A0S = strA0Z2;
                    anonymousClass8352.A0V = list;
                    return AbstractC165607oQ.A0Y(anonymousClass837A052.A2N(), c41681s6, c2h4A0V, c29xA00);
                }
                i3 = 2132029978;
                if (zA1W) {
                }
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z22 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A0522 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A0522.A2R(this.A00);
                AnonymousClass835 anonymousClass83522 = anonymousClass837A0522.A01;
                anonymousClass83522.A0P = strA0s;
                anonymousClass83522.A0D = C29V.A09;
                anonymousClass83522.A0E = C29T.A03;
                anonymousClass83522.A0O = strA0f;
                anonymousClass83522.A0C = C29V.A0B;
                anonymousClass83522.A03 = 1;
                anonymousClass83522.A0S = strA0Z22;
                anonymousClass83522.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A0522.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 3:
                break;
            case 5:
                i3 = 2132029976;
                if (zA1W) {
                    i3 = 2132029968;
                }
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z222 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A05222 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A05222.A2R(this.A00);
                AnonymousClass835 anonymousClass835222 = anonymousClass837A05222.A01;
                anonymousClass835222.A0P = strA0s;
                anonymousClass835222.A0D = C29V.A09;
                anonymousClass835222.A0E = C29T.A03;
                anonymousClass835222.A0O = strA0f;
                anonymousClass835222.A0C = C29V.A0B;
                anonymousClass835222.A03 = 1;
                anonymousClass835222.A0S = strA0Z222;
                anonymousClass835222.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A05222.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 6:
                i3 = 2132029977;
                if (zA1W) {
                    i3 = 2132029970;
                }
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z2222 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A052222 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A052222.A2R(this.A00);
                AnonymousClass835 anonymousClass8352222 = anonymousClass837A052222.A01;
                anonymousClass8352222.A0P = strA0s;
                anonymousClass8352222.A0D = C29V.A09;
                anonymousClass8352222.A0E = C29T.A03;
                anonymousClass8352222.A0O = strA0f;
                anonymousClass8352222.A0C = C29V.A0B;
                anonymousClass8352222.A03 = 1;
                anonymousClass8352222.A0S = strA0Z2222;
                anonymousClass8352222.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A052222.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 7:
                i3 = 2132029981;
                if (z2) {
                }
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z22222 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A0522222 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A0522222.A2R(this.A00);
                AnonymousClass835 anonymousClass83522222 = anonymousClass837A0522222.A01;
                anonymousClass83522222.A0P = strA0s;
                anonymousClass83522222.A0D = C29V.A09;
                anonymousClass83522222.A0E = C29T.A03;
                anonymousClass83522222.A0O = strA0f;
                anonymousClass83522222.A0C = C29V.A0B;
                anonymousClass83522222.A03 = 1;
                anonymousClass83522222.A0S = strA0Z22222;
                anonymousClass83522222.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A0522222.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 8:
                strA06 = A06(contextA00, c166127pQ.A01);
                i2 = 2132029966;
                strA0f = C18O.A0f(contextA00, strA06, i2);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z222222 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A05222222 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A05222222.A2R(this.A00);
                AnonymousClass835 anonymousClass835222222 = anonymousClass837A05222222.A01;
                anonymousClass835222222.A0P = strA0s;
                anonymousClass835222222.A0D = C29V.A09;
                anonymousClass835222222.A0E = C29T.A03;
                anonymousClass835222222.A0O = strA0f;
                anonymousClass835222222.A0C = C29V.A0B;
                anonymousClass835222222.A03 = 1;
                anonymousClass835222222.A0S = strA0Z222222;
                anonymousClass835222222.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A05222222.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 9:
                i3 = 2132029971;
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z2222222 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A052222222 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A052222222.A2R(this.A00);
                AnonymousClass835 anonymousClass8352222222 = anonymousClass837A052222222.A01;
                anonymousClass8352222222.A0P = strA0s;
                anonymousClass8352222222.A0D = C29V.A09;
                anonymousClass8352222222.A0E = C29T.A03;
                anonymousClass8352222222.A0O = strA0f;
                anonymousClass8352222222.A0C = C29V.A0B;
                anonymousClass8352222222.A03 = 1;
                anonymousClass8352222222.A0S = strA0Z2222222;
                anonymousClass8352222222.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A052222222.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 10:
                i3 = 2132029969;
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z22222222 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A0522222222 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A0522222222.A2R(this.A00);
                AnonymousClass835 anonymousClass83522222222 = anonymousClass837A0522222222.A01;
                anonymousClass83522222222.A0P = strA0s;
                anonymousClass83522222222.A0D = C29V.A09;
                anonymousClass83522222222.A0E = C29T.A03;
                anonymousClass83522222222.A0O = strA0f;
                anonymousClass83522222222.A0C = C29V.A0B;
                anonymousClass83522222222.A03 = 1;
                anonymousClass83522222222.A0S = strA0Z22222222;
                anonymousClass83522222222.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A0522222222.A2N(), c41681s6, c2h4A0V, c29xA00);
            case 11:
                i3 = 2132029974;
                strA0f = contextA00.getString(i3);
                C24750yX.A0C(strA0f);
                switch (c166127pQ.A05.intValue()) {
                }
                String strA0Z222222222 = AbstractC10760Rg.A0Z("ls://circleicon?icon=currency-usd&iconColor=staticWhite&circleColor=", str3);
                AnonymousClass837 anonymousClass837A05222222222 = AnonymousClass835.A05(c41681s62);
                anonymousClass837A05222222222.A2R(this.A00);
                AnonymousClass835 anonymousClass835222222222 = anonymousClass837A05222222222.A01;
                anonymousClass835222222222.A0P = strA0s;
                anonymousClass835222222222.A0D = C29V.A09;
                anonymousClass835222222222.A0E = C29T.A03;
                anonymousClass835222222222.A0O = strA0f;
                anonymousClass835222222222.A0C = C29V.A0B;
                anonymousClass835222222222.A03 = 1;
                anonymousClass835222222222.A0S = strA0Z222222222;
                anonymousClass835222222222.A0V = list;
                return AbstractC165607oQ.A0Y(anonymousClass837A05222222222.A2N(), c41681s6, c2h4A0V, c29xA00);
            default:
                throw C18N.A16();
        }
    }
}
