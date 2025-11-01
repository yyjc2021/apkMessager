package p000X;

import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.CZc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26220CZc {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str, String str2, String str3, String str4, long j) {
        int iA05;
        int iA052;
        boolean z;
        DateFormat dateInstance;
        C24750yX.A0G(str, 1);
        if (str2 != null) {
            try {
                iA05 = AbstractC22737Aql.A05(str2);
            } catch (C39712Ith unused) {
                AbstractC36971HgL.A02("DatetimeTextProviderUtils", "Error while parsing DateTime format");
            }
        } else {
            iA05 = 2;
        }
        if (str3 != null) {
            try {
                iA052 = AbstractC22737Aql.A05(str3);
            } catch (C39712Ith unused2) {
                AbstractC36971HgL.A02("DatetimeTextProviderUtils", "Error while parsing Time format");
            }
        } else {
            iA052 = iA05;
        }
        if (str2 == null) {
            str2 = SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 3076014) {
            if (iHashCode == 3560141) {
                if (str.equals("time")) {
                    dateInstance = DateFormat.getTimeInstance(iA052);
                    C24750yX.A0C(dateInstance);
                }
                throw AbstractC10760Rg.A04("Unknown dateformat type: ", str);
            }
            if (iHashCode == 1793702779 && str.equals("datetime")) {
                dateInstance = DateFormat.getDateTimeInstance(iA05, iA052);
                C24750yX.A0C(dateInstance);
            }
            throw AbstractC10760Rg.A04("Unknown dateformat type: ", str);
            if (str4 == null) {
                str4 = Calendar.getInstance().getTimeZone().getID();
            }
            TimeZone timeZone = TimeZone.getTimeZone(str4);
            C24750yX.A0C(timeZone);
            dateInstance.setTimeZone(timeZone);
            String str5 = dateInstance.format(AbstractC22360AkL.A0n(j));
            C24750yX.A0C(str5);
            return str5;
        }
        if (str.equals("date")) {
            if (str2.equals("short") || str2.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM) || str2.equals("long")) {
                z = true;
                if (z) {
                    dateInstance = new SimpleDateFormat(str2, Locale.US);
                } else {
                    try {
                        dateInstance = DateFormat.getDateInstance(AbstractC22737Aql.A05(str2));
                        C24750yX.A0F(dateInstance);
                    } catch (C39712Ith unused3) {
                        dateInstance = DateFormat.getDateInstance(2);
                        C24750yX.A0F(dateInstance);
                    }
                }
            } else {
                z = false;
                if (str2.equals("full")) {
                }
                if (z) {
                }
            }
            if (str4 == null) {
            }
            TimeZone timeZone2 = TimeZone.getTimeZone(str4);
            C24750yX.A0C(timeZone2);
            dateInstance.setTimeZone(timeZone2);
            String str52 = dateInstance.format(AbstractC22360AkL.A0n(j));
            C24750yX.A0C(str52);
            return str52;
        }
        throw AbstractC10760Rg.A04("Unknown dateformat type: ", str);
    }
}
