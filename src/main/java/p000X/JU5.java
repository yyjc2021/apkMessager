package p000X;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.time.zone.ZoneRulesException;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public final class JU5 {
    public final long A00;
    public final long A01;
    public final Iterable A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final TimeZone A07;

    public JU5(String str, String str2, String str3, String str4, String str5, long j, long j2) {
        this.A05 = str == null ? "" : str;
        this.A03 = str2;
        this.A04 = str3;
        this.A01 = j;
        this.A00 = j2 >= j ? j2 : j;
        TimeZone timeZone = TimeZone.getDefault();
        if (str4 == null || str4.length() == 0) {
            C24750yX.A0F(timeZone);
        } else {
            try {
                TimeZone timeZone2 = TimeZone.getTimeZone(ZoneId.of(str4));
                C24750yX.A0C(timeZone2);
                timeZone = timeZone2;
            } catch (ZoneRulesException | DateTimeException e) {
                C18960nH.A0H("BKBloksActionMsgEventsExportToCalendarImpl", AbstractC10760Rg.A0Z("Invalid timezone string: ", str4), e);
                C24750yX.A0F(timeZone);
            }
        }
        this.A07 = timeZone;
        this.A06 = str5;
        this.A02 = C17700kr.A00;
    }
}
