package p000X;

import android.icu.text.DisplayContext;
import android.icu.text.RelativeDateTimeFormatter;
import android.icu.util.ULocale;
import android.text.format.DateUtils;

/* loaded from: classes6.dex */
public final class D4I {
    public final C273418w A00 = AbstractC93734aB.A0d();

    public static CharSequence A00(C41681s6 c41681s6, D4I d4i, Number number) {
        C24750yX.A0C(number);
        return d4i.A01(c41681s6, number.longValue());
    }

    public final CharSequence A01(C41681s6 c41681s6, long j) {
        double d;
        RelativeDateTimeFormatter.Direction direction;
        RelativeDateTimeFormatter.RelativeUnit relativeUnit;
        CharSequence relativeTimeSpanString;
        C0M4 c0m4 = this.A00.A00;
        long jA0F = C18P.A0F(c0m4) - j;
        if (jA0F < 1000) {
            return c41681s6.A0P(2132030657);
        }
        if (jA0F <= 604800000) {
            relativeTimeSpanString = DateUtils.getRelativeTimeSpanString(j, C18P.A0F(c0m4), 0L, 1);
        } else {
            RelativeDateTimeFormatter relativeDateTimeFormatter = RelativeDateTimeFormatter.getInstance(ULocale.forLocale(AbstractC165617oR.A0A(c41681s6.A0C.getApplicationContext()).locale), null, RelativeDateTimeFormatter.Style.LONG, DisplayContext.CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE);
            if (jA0F < 2419200000L) {
                d = jA0F / 604800000;
                direction = RelativeDateTimeFormatter.Direction.LAST;
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.WEEKS;
            } else if (jA0F < 31449600000L) {
                d = jA0F / 2419200000L;
                direction = RelativeDateTimeFormatter.Direction.LAST;
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MONTHS;
            } else {
                d = jA0F / 31449600000L;
                direction = RelativeDateTimeFormatter.Direction.LAST;
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.YEARS;
            }
            relativeTimeSpanString = relativeDateTimeFormatter.format(d, direction, relativeUnit);
        }
        C24750yX.A0F(relativeTimeSpanString);
        return relativeTimeSpanString;
    }
}
