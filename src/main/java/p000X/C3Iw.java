package p000X;

import android.content.Context;
import android.text.format.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.3Iw, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Iw {
    public final String A00(Context context, Long l) {
        int i;
        SimpleDateFormat simpleDateFormatA04;
        String string = "";
        if (l != null) {
            long jLongValue = l.longValue();
            switch ((DateUtils.isToday(jLongValue) ? C0RG.A01 : DateUtils.isToday(jLongValue + 86400000) ? C0RG.A00 : DateUtils.isToday(jLongValue - 86400000) ? C0RG.A0C : ((int) Math.abs(((((Calendar.getInstance().getTimeInMillis() - jLongValue) / 1000) / 60) / 60) / 24)) < 180 ? C0RG.A0N : C0RG.A0Y).intValue()) {
                case 0:
                    i = 2132024669;
                    break;
                case 1:
                    i = 2132024667;
                    break;
                case 2:
                    i = 2132024668;
                    break;
                case 3:
                    simpleDateFormatA04 = ((C56862gg) C272118f.A01(65554)).A04();
                    string = simpleDateFormatA04.format(new Date(jLongValue));
                    C24750yX.A0C(string);
                    break;
                default:
                    simpleDateFormatA04 = ((C56862gg) C272118f.A01(65554)).A05();
                    string = simpleDateFormatA04.format(new Date(jLongValue));
                    C24750yX.A0C(string);
                    break;
            }
            string = context.getString(i);
            C24750yX.A0C(string);
        }
        return string;
    }
}
