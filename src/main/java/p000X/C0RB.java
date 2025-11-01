package p000X;

import android.content.res.Resources;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableSet;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.0RB */
/* loaded from: classes.dex */
public abstract class C0RB {
    public static final Set A00;

    /* JADX WARN: Removed duplicated region for block: B:140:0x0096 A[PHI: r2 r10
      0x0096: PHI (r2v28 java.lang.String) = (r2v10 java.lang.String), (r2v37 java.lang.String) binds: [B:179:0x014a, B:139:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r10v7 java.lang.String) = (r10v2 java.lang.String), (r10v8 java.lang.String) binds: [B:179:0x014a, B:139:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0170 A[PHI: r2 r10
      0x0170: PHI (r2v26 java.lang.String) = (r2v10 java.lang.String), (r2v37 java.lang.String) binds: [B:177:0x0147, B:139:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r10v5 java.lang.String) = (r10v2 java.lang.String), (r10v8 java.lang.String) binds: [B:177:0x0147, B:139:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(Resources resources, Integer num, Integer num2, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        String strA00;
        String str;
        int i;
        String string;
        C24750yX.A0G(resources, 1);
        Locale locale = resources.getConfiguration().getLocales().isEmpty() ? Locale.getDefault(Locale.Category.FORMAT) : resources.getConfiguration().getLocales().get(0);
        if (num == null) {
            return "";
        }
        int iIntValue = num.intValue();
        if (iIntValue >= (num2 != null ? num2.intValue() : HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS)) {
            Integer num3 = A00.contains(locale) ? C0RG.A00 : C0RG.A01;
            Integer num4 = C0RG.A00;
            if (num3 != num4 || num2 == null) {
                double d = iIntValue;
                int i2 = num3.intValue() != 0 ? 3 : 4;
                double d2 = i2;
                double dPow = d / Math.pow(Math.pow(10.0d, d2), Math.floor(Math.floor(Math.log10(d)) / d2));
                if (z2) {
                    double dRound = z3 ? Math.round(dPow * 10.0d) / 10.0f : dPow >= Math.pow(10.0d, (double) (i2 - 1)) ? Math.floor(dPow) : Math.floor(dPow * 10.0d) / 10.0d;
                    strA00 = StringLocaleUtil.A00(((int) Math.floor(10.0d * dRound)) % 10 == 0 ? "%.0f" : "%.1f", Double.valueOf(dRound));
                } else {
                    strA00 = StringLocaleUtil.A00("%d", AnonymousClass001.A1Z((int) dPow));
                }
                int i3 = 0;
                int iPow = 1;
                while (true) {
                    int i4 = num3.intValue() != 0 ? 3 : 4;
                    if (i4 + i3 > (num3.intValue() != 0 ? 9 : 8)) {
                        break;
                    }
                    iPow *= (int) Math.pow(10.0d, i4);
                    if (iPow > d) {
                        break;
                    }
                    i3 += i4;
                }
                str = "%s";
                if (i3 == 3) {
                    i = 2132033144;
                    if (z) {
                        i = 2132033145;
                    }
                } else if (i3 == 4) {
                    i = 2132033143;
                } else if (i3 == 6) {
                    i = 2132033140;
                    if (z) {
                        i = 2132033141;
                    }
                } else if (i3 == 8) {
                    i = 2132033139;
                } else {
                    if (i3 != 9) {
                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Invalid multiplier: ", i3));
                    }
                    i = 2132033137;
                    if (z) {
                        i = 2132033138;
                    }
                }
                string = resources.getString(i, StringFormatUtil.formatStrLocaleSafe(str, strA00));
            } else {
                double dIntValue = num2.intValue();
                double dPow2 = Math.pow(10.0d, num4.intValue() != 0 ? 3 : 4);
                if (dIntValue < dPow2) {
                    double d3 = iIntValue;
                    int i5 = C0RG.A01.intValue() != 0 ? 3 : 4;
                    double dPow3 = Math.pow(10.0d, i5);
                    if (d3 >= dPow3 && d3 < dPow2) {
                        strA00 = StringLocaleUtil.A00("%d", AnonymousClass001.A1Z((int) (d3 / dPow3)));
                        str = "%s";
                        if (i5 != 3) {
                        }
                    }
                    string = resources.getString(i, StringFormatUtil.formatStrLocaleSafe(str, strA00));
                }
            }
        } else {
            if (locale == null) {
                throw AnonymousClass001.A0O();
            }
            string = NumberFormat.getNumberInstance(locale).format(num);
        }
        C24750yX.A0C(string);
        return string;
    }

    static {
        ImmutableSet immutableSetA05 = ImmutableSet.A05(Locale.CHINA, Locale.TAIWAN, Locale.JAPAN, Locale.KOREA);
        C24750yX.A0C(immutableSetA05);
        A00 = immutableSetA05;
    }
}
