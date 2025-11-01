package p000X;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.N4f, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48417N4f {
    public static final Integer A00(Integer num) {
        if (num == null || num.intValue() >= 1000) {
            return num;
        }
        String string = num.toString();
        int length = string.length();
        Integer numValueOf = null;
        if (length == 0 || length > 2) {
            return null;
        }
        if (length == 1) {
            string = AbstractC10760Rg.A0N(string, '0');
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy", AbstractC47065Mbj.A00());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy", AbstractC47065Mbj.A00());
        try {
            Date date = simpleDateFormat.parse(string);
            if (date != null) {
                String str = simpleDateFormat2.format(date);
                C24750yX.A0C(str);
                numValueOf = Integer.valueOf(Integer.parseInt(str));
                return numValueOf;
            }
        } catch (ParseException unused) {
        }
        return numValueOf;
    }

    public static final C03R A01(String str) {
        C03R c03rA17 = null;
        if (str == null) {
            return null;
        }
        try {
            Date date = new SimpleDateFormat("MM/yyyy", AbstractC47065Mbj.A00()).parse(AbstractC18140lj.A0Y(str, " ", ""));
            if (date != null) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                c03rA17 = C18N.A17(Integer.valueOf(calendar.get(2) + 1), A00(Integer.valueOf(calendar.get(1))));
                return c03rA17;
            }
        } catch (ParseException unused) {
        }
        return c03rA17;
    }
}
