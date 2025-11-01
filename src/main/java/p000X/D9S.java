package p000X;

import android.content.res.Resources;
import android.text.format.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public abstract class D9S {
    public static final BT1 A00(long j) throws Resources.NotFoundException {
        String strA02;
        int i;
        Resources resourcesA0E = AbstractC93754aD.A0E();
        long millis = TimeUnit.SECONDS.toMillis(j);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(millis));
        Date time = calendar.getTime();
        C24750yX.A0F(time);
        String strA022 = A02("h:mm a", time);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        int i2 = calendar.get(6);
        int i3 = calendar2.get(6);
        if (i2 == i3) {
            i = 2132018205;
        } else {
            if (i2 != i3 + 1) {
                strA02 = A02(i2 <= i3 + 6 ? "EEEE" : "MM/dd/yy", time);
                C24750yX.A0F(strA02);
                return new BT1(strA02, strA022, 21);
            }
            i = 2132018206;
        }
        strA02 = resourcesA0E.getString(i);
        C24750yX.A0F(strA02);
        return new BT1(strA02, strA022, 21);
    }

    public static final BT1 A01(long j) {
        Date dateA03 = A03(j);
        return new BT1(A02("EEEE", dateA03), A02("h:mm a", dateA03), 21);
    }

    public static final String A02(String str, Date date) {
        return DateFormat.format(DateFormat.getBestDateTimePattern(AbstractC22364AkP.A0E().A04(), str), date).toString();
    }

    public static final Date A03(long j) {
        long millis = TimeUnit.SECONDS.toMillis(j);
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.set(7, 2);
        calendar.set(11, 0);
        AbstractC22362AkN.A1W(calendar);
        Date date = new Date(AbstractC22354AkF.A0z(calendar).getTime() + millis);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        return AbstractC22354AkF.A0z(calendar2);
    }
}
