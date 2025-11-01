package p000X;

import android.content.Context;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public final class JB4 {
    public Context A00;
    public C56862gg A01;
    public C78543ks A02;
    public C78543ks A03;
    public C41705Jm8 A04;
    public C1Ae A05;

    public final String A00(TimeZone timeZone, long j) {
        C24750yX.A0G(timeZone, 1);
        SimpleDateFormat simpleDateFormatA08 = this.A01.A08();
        simpleDateFormatA08.setTimeZone(timeZone);
        long j2 = j * 1000;
        String string = this.A00.getString(2132034542, simpleDateFormatA08.format(Long.valueOf(j2)), A02(timeZone, j), timeZone.getDisplayName(timeZone.inDaylightTime(new Date(j2)), 0));
        C24750yX.A0C(string);
        return string;
    }

    public final String A01(TimeZone timeZone, long j) {
        C24750yX.A0G(timeZone, 1);
        SimpleDateFormat simpleDateFormatA09 = this.A01.A09();
        simpleDateFormatA09.setTimeZone(timeZone);
        String str = simpleDateFormatA09.format(AbstractC22360AkL.A0n(j));
        C24750yX.A0C(str);
        return str;
    }

    public final String A02(TimeZone timeZone, long j) {
        C24750yX.A0G(timeZone, 1);
        DateFormat dateFormatA00 = this.A01.A00();
        dateFormatA00.setTimeZone(timeZone);
        String str = dateFormatA00.format(AbstractC22360AkL.A0n(j));
        C24750yX.A0C(str);
        return str;
    }

    public final String A03(TimeZone timeZone, long j, long j2) {
        C24750yX.A0G(timeZone, 2);
        if (j2 == j) {
            return A02(timeZone, j);
        }
        String string = this.A00.getString(2132018696, A02(timeZone, j), A02(timeZone, j2), timeZone.getDisplayName(timeZone.inDaylightTime(ECI.A14(j)), 0));
        C24750yX.A0F(string);
        return string;
    }
}
