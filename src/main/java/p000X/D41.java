package p000X;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class D41 {
    public static final D41 A00 = new D41();

    public final EnumC25962CLi A00(C5qI c5qI) {
        C24750yX.A0G(c5qI, 0);
        if (c5qI.A01 == 0) {
            return EnumC25962CLi.A03;
        }
        long j = c5qI.A06;
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.set(11, 0);
        AbstractC22362AkN.A1W(calendar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (j >= timeUnit.toMicros(calendar.getTimeInMillis())) {
            return EnumC25962CLi.A04;
        }
        Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
        calendar2.set(11, 0);
        AbstractC22362AkN.A1W(calendar2);
        if (j < timeUnit.toMicros(calendar2.getTimeInMillis())) {
            return EnumC25962CLi.A02;
        }
        return null;
    }
}
