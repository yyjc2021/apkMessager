package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.25C */
/* loaded from: classes2.dex */
public final class C25C {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C25C(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67934);
        this.A00 = C273518x.A00(65663);
    }

    public static final long A00() {
        Calendar calendar = Calendar.getInstance();
        return (calendar.get(11) * 3600) + (calendar.get(12) * 60) + calendar.get(13);
    }

    public static final String A01(long j) {
        if (j >= 86400) {
            j -= 86400;
        }
        LocalTime localTimeOfSecondOfDay = LocalTime.ofSecondOfDay(j);
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("h:mm a");
        if (localTimeOfSecondOfDay.getMinute() == 0) {
            dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("h a");
        }
        String str = localTimeOfSecondOfDay.format(dateTimeFormatterOfPattern);
        C24750yX.A0C(str);
        return str;
    }

    private final boolean A02() throws NumberFormatException {
        C25D c25d;
        int i;
        C25D c25d2;
        int i2 = Calendar.getInstance().get(7);
        String strBGH = ((FbSharedPreferences) this.A00.A00.get()).BGH(((C25A) this.A01.A00.get()).A01());
        if (strBGH == null) {
            strBGH = "-1";
        }
        List listA0N = AbstractC18130li.A0N(strBGH, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0N, 10));
        Iterator it = listA0N.iterator();
        while (it.hasNext()) {
            int i3 = Integer.parseInt((String) it.next());
            C25D[] c25dArrValues = C25D.values();
            int length = c25dArrValues.length;
            while (true) {
                if (i >= length) {
                    c25d2 = null;
                    break;
                }
                c25d2 = c25dArrValues[i];
                i = c25d2.msysValue != i3 ? i + 1 : 0;
            }
            arrayList.add(c25d2);
        }
        C25D[] c25dArrValues2 = C25D.values();
        int length2 = c25dArrValues2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                c25d = null;
                break;
            }
            c25d = c25dArrValues2[i4];
            if (c25d.calendarMapping == i2) {
                break;
            }
            i4++;
        }
        return arrayList.contains(c25d);
    }

    public final long A03() {
        if (!A02()) {
            return Long.MAX_VALUE;
        }
        C0M4 c0m4 = this.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C0M4 c0m42 = this.A01.A00;
        if (fbSharedPreferencesA0R.AxM(((C25A) c0m42.get()).A00(), -1L) >= A00()) {
            return C18N.A0R(c0m4).AxM(((C25A) c0m42.get()).A03(), -1L) - A00();
        }
        return Long.MAX_VALUE;
    }

    public final String A04() {
        return A01(C273418w.A0B(this.A00).AxM(((C25A) C273418w.A0D(this.A01)).A00(), -1L));
    }

    public final String A05() {
        return A01(C273418w.A0B(this.A00).AxM(((C25A) C273418w.A0D(this.A01)).A03(), -1L));
    }

    public final boolean A06() {
        if (!A02()) {
            return false;
        }
        C0M4 c0m4 = this.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C0M4 c0m42 = this.A01.A00;
        long jAxM = fbSharedPreferencesA0R.AxM(((C25A) c0m42.get()).A03(), -1L);
        long jAxM2 = C18N.A0R(c0m4).AxM(((C25A) c0m42.get()).A00(), -1L);
        long j = jAxM + 1;
        long jA00 = A00();
        return j <= jA00 && jA00 < jAxM2;
    }
}
