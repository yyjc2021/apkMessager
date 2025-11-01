package p000X;

import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.Notation;
import android.icu.number.NumberFormatter;
import android.icu.number.Precision;
import java.math.RoundingMode;
import java.util.Locale;

/* renamed from: X.JBt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40376JBt {
    public static String A00(Locale locale, int i) {
        return ((LocalizedNumberFormatter) ((LocalizedNumberFormatter) ((LocalizedNumberFormatter) NumberFormatter.withLocale(locale).notation(Notation.compactShort())).precision(Precision.maxFraction(1))).roundingMode(RoundingMode.DOWN)).format(i).toString();
    }
}
