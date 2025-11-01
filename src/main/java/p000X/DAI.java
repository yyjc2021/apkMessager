package p000X;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes6.dex */
public final class DAI {
    public static final DAI A00 = new DAI();

    public static final long A00() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        calendar.set(11, 0);
        AbstractC22362AkN.A1W(calendar);
        return AbstractC93734aB.A07(calendar.getTimeInMillis());
    }

    public static final String A01(int i) {
        Date date = new Date(AbstractC22355AkG.A04(i));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM dd", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(date);
        C24750yX.A0C(str);
        return str;
    }

    public static final String A02(Context context, int i) {
        return C0RB.A00(C18N.A0F(context), Integer.valueOf(i), null, false, true, true);
    }

    public final C03R A03(EnumC25998CMs enumC25998CMs, Integer num) {
        Integer numValueOf;
        long jA00;
        long jA002;
        C18O.A1K(num, 0, enumC25998CMs);
        if (num.intValue() != 0) {
            numValueOf = Integer.valueOf((int) (A00() - ((((enumC25998CMs.A00() * 2) * 24) * 60) * 60)));
            jA00 = A00() - 1;
            jA002 = enumC25998CMs.A00() * 24 * 60 * 60;
        } else {
            numValueOf = Integer.valueOf((int) (A00() - (((enumC25998CMs.A00() * 24) * 60) * 60)));
            jA00 = A00();
            jA002 = 1;
        }
        return C18O.A0y(numValueOf, (int) (jA00 - jA002));
    }
}
