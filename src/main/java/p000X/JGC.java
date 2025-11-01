package p000X;

import android.content.Context;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class JGC {
    public static String A00(HTZ htz) {
        Object objValueOf;
        boolean z;
        int i = htz.A05;
        if (i == 13319) {
            return AbstractC26220CZc.A00(AbstractC22357AkI.A11(htz, "date", 38), htz.A0E(), htz.A0F(), htz.A0I(), htz.getLong(36, 0L));
        }
        if (i != 13950) {
            AbstractC36971HgL.A02("BloksTextProviderMapper", AbstractC10760Rg.A0V("Unrecognized Text provider with style id ", i));
            return "";
        }
        Context context = HY0.A00().A00;
        C24750yX.A0C(context);
        Locale locale = AbstractC165617oR.A0A(context).locale;
        String strA0G = htz.A0G();
        if (AbstractC29281Ij.A09(strA0G)) {
            objValueOf = 0;
        } else {
            C24750yX.A0F(strA0G);
            objValueOf = Double.valueOf(Double.parseDouble(strA0G));
        }
        String strA0E = htz.A0E();
        if (strA0E == null) {
            return objValueOf.toString();
        }
        C24750yX.A0F(locale);
        Currency currency = Currency.getInstance(strA0E);
        C24750yX.A0C(currency);
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setCurrency(currency);
        DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
        DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
        if (decimalFormatSymbols.getGroupingSeparator() == '\u202f') {
            decimalFormatSymbols.setGroupingSeparator(' ');
            z = true;
        } else {
            z = false;
        }
        if (decimalFormatSymbols.getDecimalSeparator() != '\u202f') {
            if (z) {
            }
            decimalFormat.setMaximumFractionDigits(0);
            String str = currencyInstance.format(objValueOf);
            C24750yX.A0C(str);
            return str;
        }
        decimalFormatSymbols.setDecimalSeparator(' ');
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        decimalFormat.setMaximumFractionDigits(0);
        String str2 = currencyInstance.format(objValueOf);
        C24750yX.A0C(str2);
        return str2;
    }
}
