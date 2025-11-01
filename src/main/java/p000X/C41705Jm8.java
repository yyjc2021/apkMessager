package p000X;

import android.content.Context;
import android.content.IntentFilter;
import com.facebook.orca.R;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.Jm8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41705Jm8 {
    public InterfaceC17960lN A00;
    public TimeZone A01;
    public TimeZone A02;
    public DateFormat A03;
    public DateFormat A04;
    public DateFormat A05;
    public DateFormat A06;
    public DateFormat A07;
    public DateFormat A08;
    public DateFormat A09;
    public DateFormat A0A;
    public DateFormat A0B;
    public DateFormat A0C;
    public DateFormat A0D;
    public DateFormat A0E;
    public final Context A0F;
    public final InterfaceC12750aj A0G;

    public C41705Jm8() {
        Context contextA0D = C18N.A0D();
        TimeZone timeZone = (TimeZone) AbstractC272018e.A05(115114);
        C24750yX.A0G(timeZone, 2);
        C43225KbC c43225KbC = C43225KbC.A00;
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        Locale locale = (Locale) AbstractC272018e.A05(98392);
        this.A0F = contextA0D;
        this.A00 = interfaceC17960lN;
        this.A0G = C43224KbB.A00;
        String str = J1Z.A01;
        String str2 = J1Z.A02;
        String str3 = J1Z.A00;
        J1Z.A01 = str;
        J1Z.A02 = str2;
        J1Z.A00 = str3;
        contextA0D.getString(2132034549);
        contextA0D.getString(2132022394);
        contextA0D.getString(2132022392);
        contextA0D.getString(2132022393);
        contextA0D.getString(2132022389);
        A01(locale, timeZone, this.A02);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        C03Z.A00(new C37030HhP(this, locale, c43225KbC), this.A0F, intentFilter);
    }

    public static SimpleDateFormat A00(String str, Locale locale, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(android.text.format.DateFormat.getBestDateTimePattern(locale, str), locale);
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat;
    }

    public final synchronized void A01(Locale locale, TimeZone timeZone, TimeZone timeZone2) {
        Context context;
        int i;
        DateFormat timeInstance;
        C24750yX.A0G(locale, 0);
        this.A01 = timeZone;
        this.A02 = timeZone2;
        if (timeZone == null || !timeZone.hasSameRules(timeZone2)) {
            context = this.A0F;
            context.getString(2132022387);
            context.getString(2132022391);
            i = 2132022388;
        } else {
            context = this.A0F;
            context.getString(2132022388);
            i = 2132022390;
        }
        context.getString(i);
        String[] stringArray = context.getResources().getStringArray(R.array._name_removed__res_0x7f03001a);
        C24750yX.A0C(stringArray);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(J1Z.A02, locale);
        simpleDateFormat.setTimeZone(timeZone);
        this.A05 = simpleDateFormat;
        SimpleDateFormat simpleDateFormatA00 = A00("EEEMMMd", locale, timeZone);
        simpleDateFormatA00.setTimeZone(timeZone);
        this.A0C = simpleDateFormatA00;
        SimpleDateFormat simpleDateFormatA002 = A00("EEEMMMdyyyy", locale, timeZone);
        simpleDateFormatA002.setTimeZone(timeZone);
        this.A0D = simpleDateFormatA002;
        this.A04 = A00(android.text.format.DateFormat.is24HourFormat(context) ? "HH:mm" : "h:mm a", locale, timeZone);
        if (android.text.format.DateFormat.is24HourFormat(context)) {
            timeInstance = new SimpleDateFormat("HH:mm", locale);
        } else {
            timeInstance = DateFormat.getTimeInstance(3, locale);
            if (timeInstance instanceof SimpleDateFormat) {
                DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
                dateFormatSymbols.setAmPmStrings(stringArray);
                ((SimpleDateFormat) timeInstance).setDateFormatSymbols(dateFormatSymbols);
            }
        }
        timeInstance.setTimeZone(timeZone);
        this.A0E = timeInstance;
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(J1Z.A00, locale);
        simpleDateFormat2.setTimeZone(timeZone);
        this.A06 = simpleDateFormat2;
        SimpleDateFormat simpleDateFormatA003 = A00("MMMMyyyy", locale, timeZone);
        simpleDateFormatA003.setTimeZone(timeZone);
        this.A09 = simpleDateFormatA003;
        SimpleDateFormat simpleDateFormatA004 = A00("MMMd", locale, timeZone);
        simpleDateFormatA004.setTimeZone(timeZone);
        this.A07 = simpleDateFormatA004;
        SimpleDateFormat simpleDateFormatA005 = A00("MMMdyyyy", locale, timeZone);
        simpleDateFormatA005.setTimeZone(timeZone);
        this.A08 = simpleDateFormatA005;
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("MMM", locale);
        simpleDateFormat3.setTimeZone(timeZone);
        this.A0B = simpleDateFormat3;
        this.A0A = A00("d", locale, timeZone);
        this.A03 = A00("dd", locale, timeZone);
        if (!C24750yX.areEqual(Locale.US, locale)) {
            Calendar.getInstance().getFirstDayOfWeek();
        }
    }
}
