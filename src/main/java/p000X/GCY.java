package p000X;

import android.content.Context;
import android.provider.Settings;
import android.text.format.DateFormat;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.google.common.collect.ImmutableList;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GCY {
    public final C273418w A00;
    public final C273418w A01 = AbstractC93734aB.A0d();
    public final Context A02;

    public GCY() {
        Context contextA00 = FbInjector.A00();
        this.A02 = contextA00;
        C24750yX.A0C(contextA00);
        this.A00 = C27791Ba.A00(contextA00, 100570);
    }

    public final C35511Gta A00(Integer num) throws ParseException {
        String strA0t;
        C35511Gta c35511Gta;
        boolean z;
        String string;
        Integer num2;
        long jA07;
        Locale locale;
        Date date;
        Date date2;
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
                Context context = this.A02;
                strA0t = C18N.A0t(context, 2132020765);
                string = context.getString(2132020771);
                date2 = new Date(C273418w.A00(this.A01) + 900000);
                num2 = C0RG.A00;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(date2.getTime());
                z = true;
                NotificationSetting notificationSetting = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            case 1:
                Context context2 = this.A02;
                strA0t = C18N.A0t(context2, 2132020766);
                string = context2.getString(2132020772);
                date2 = new Date(C273418w.A00(this.A01) + 3600000);
                num2 = C0RG.A01;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(date2.getTime());
                z = true;
                NotificationSetting notificationSetting2 = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting2, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting2;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            case 2:
                Context context3 = this.A02;
                strA0t = C18N.A0t(context3, 2132020764);
                string = context3.getString(2132020770);
                date2 = new Date(C273418w.A00(this.A01) + 28800000);
                num2 = C0RG.A0C;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(date2.getTime());
                z = true;
                NotificationSetting notificationSetting22 = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting22, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting22;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            case 3:
                Context context4 = this.A02;
                strA0t = C18N.A0t(context4, 2132020767);
                string = context4.getString(2132020773);
                date2 = new Date(C273418w.A00(this.A01) + 86400000);
                num2 = C0RG.A0N;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(date2.getTime());
                z = true;
                NotificationSetting notificationSetting222 = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting222, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting222;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            case 4:
                long jA00 = C273418w.A00(this.A01);
                FWJ fwj = (FWJ) C273418w.A0D(this.A00);
                Date time = null;
                try {
                    String string2 = Settings.System.getString(fwj.A00.getContentResolver(), "next_alarm_formatted");
                    if (string2 != null) {
                        try {
                            String bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "Ehma");
                            locale = fwj.A02;
                            date = new SimpleDateFormat(bestDateTimePattern, locale).parse(string2);
                        } catch (ParseException unused) {
                            String bestDateTimePattern2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EHm");
                            locale = fwj.A02;
                            date = new SimpleDateFormat(bestDateTimePattern2, locale).parse(string2);
                        }
                        Calendar calendar = Calendar.getInstance(locale);
                        calendar.setTime(date);
                        Calendar calendar2 = Calendar.getInstance(fwj.A02);
                        calendar2.setTimeInMillis(fwj.A01.now());
                        Calendar calendar3 = (Calendar) calendar2.clone();
                        calendar3.set(7, calendar.get(7));
                        calendar3.set(11, calendar.get(11));
                        calendar3.set(12, calendar.get(12));
                        calendar3.set(13, 0);
                        calendar3.set(14, 0);
                        if (calendar3.before(calendar2)) {
                            calendar3.add(3, 1);
                        }
                        time = calendar3.getTime();
                    }
                } catch (NullPointerException | ParseException unused2) {
                }
                Date date3 = new Date(jA00 + 86400000);
                if (time == null || !time.before(date3)) {
                    return null;
                }
                Context context5 = this.A02;
                z = true;
                strA0t = AbstractC165627oS.A14(context5, DateFormat.getTimeFormat(context5).format(time), 2132020768);
                string = context5.getString(2132020774);
                num2 = C0RG.A0Y;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(time.getTime());
                NotificationSetting notificationSetting2222 = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting2222, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting2222;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            case 5:
                Context context6 = this.A02;
                strA0t = C18N.A0t(context6, 2132020763);
                String string3 = context6.getString(2132020769);
                NotificationSetting notificationSetting3 = NotificationSetting.A05;
                Integer num3 = C0RG.A0j;
                AbstractC22360AkL.A1O(notificationSetting3, num3);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string3;
                c35511Gta.A00 = notificationSetting3;
                c35511Gta.A01 = num3;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            case 6:
                Context context7 = this.A02;
                strA0t = C18N.A0t(context7, 2132020527);
                string = context7.getString(2132020527);
                date2 = new Date(C273418w.A00(this.A01) + 86400000);
                num2 = C0RG.A0u;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(date2.getTime());
                z = true;
                NotificationSetting notificationSetting22222 = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting22222, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting22222;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            case 7:
                Context context8 = this.A02;
                strA0t = C18N.A0t(context8, 2132020529);
                string = context8.getString(2132020529);
                date2 = new Date(C273418w.A00(this.A01) + 604800000);
                num2 = C0RG.A15;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(date2.getTime());
                z = true;
                NotificationSetting notificationSetting222222 = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting222222, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting222222;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
            default:
                Context context9 = this.A02;
                strA0t = C18N.A0t(context9, 2132020528);
                string = context9.getString(2132020528);
                date2 = new Date(C273418w.A00(this.A01) + 2592000000L);
                num2 = C0RG.A1G;
                C24750yX.A0G(num2, 4);
                jA07 = AbstractC93734aB.A07(date2.getTime());
                z = true;
                NotificationSetting notificationSetting2222222 = new NotificationSetting(jA07, z, false, false);
                AbstractC22360AkL.A1O(notificationSetting2222222, num2);
                c35511Gta = new C35511Gta();
                c35511Gta.A03 = string;
                c35511Gta.A00 = notificationSetting2222222;
                c35511Gta.A01 = num2;
                c35511Gta.A02 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35511Gta;
        }
    }

    public final ImmutableList A01(ThreadKey threadKey) throws ParseException {
        ArrayList arrayListA0t;
        if (threadKey == null || !threadKey.A1H()) {
            arrayListA0t = AnonymousClass001.A0t();
            C35511Gta c35511GtaA00 = A00(C0RG.A01);
            if (c35511GtaA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            arrayListA0t.add(c35511GtaA00);
            C35511Gta c35511GtaA002 = A00(C0RG.A00);
            if (c35511GtaA002 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            arrayListA0t.add(0, c35511GtaA002);
            C35511Gta c35511GtaA003 = A00(C0RG.A0C);
            if (c35511GtaA003 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            arrayListA0t.add(c35511GtaA003);
            C35511Gta c35511GtaA004 = A00(C0RG.A0N);
            if (c35511GtaA004 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            arrayListA0t.add(c35511GtaA004);
            C35511Gta c35511GtaA005 = A00(C0RG.A0Y);
            if (c35511GtaA005 != null) {
                arrayListA0t.add(c35511GtaA005);
            }
            if (threadKey != null || C18P.A1O()) {
            }
            return C18N.A0d(arrayListA0t);
        }
        arrayListA0t = AnonymousClass001.A0t();
        C35511Gta c35511GtaA006 = A00(C0RG.A0u);
        if (c35511GtaA006 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        arrayListA0t.add(c35511GtaA006);
        C35511Gta c35511GtaA007 = A00(C0RG.A15);
        if (c35511GtaA007 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        arrayListA0t.add(c35511GtaA007);
        C35511Gta c35511GtaA008 = A00(C0RG.A1G);
        if (c35511GtaA008 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        arrayListA0t.add(c35511GtaA008);
        C35511Gta c35511GtaA009 = A00(C0RG.A0Y);
        if (c35511GtaA009 != null) {
            arrayListA0t.add(c35511GtaA009);
        }
        arrayListA0t.add(A00(C0RG.A0j));
        return C18N.A0d(arrayListA0t);
    }
}
