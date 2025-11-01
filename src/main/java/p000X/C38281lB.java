package p000X;

import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.1lB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38281lB extends DateFormat {
    public static final C38281lB A03;
    public static final DateFormat A04;
    public static final Calendar A05;
    public static final Locale A06;
    public static final TimeZone A07;
    public static final Pattern A08;
    public static final Pattern A09 = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");
    public static final String[] A0A;
    public transient DateFormat A00;
    public transient Calendar A01;
    public transient TimeZone A02;
    public Boolean _lenient;
    public final Locale _locale;
    public boolean _tzSerializedWithColon;

    static {
        try {
            A08 = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            A0A = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            A07 = timeZone;
            Locale locale = Locale.US;
            A06 = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            A04 = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            A03 = new C38281lB();
            A05 = new GregorianCalendar(timeZone, locale);
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public C38281lB(Boolean bool, Locale locale, TimeZone timeZone, boolean z) {
        this.A02 = timeZone;
        this._locale = locale;
        this._lenient = bool;
        this._tzSerializedWithColon = z;
    }

    public static int A00(String str, int i) {
        return ((str.charAt(i) - '0') * 10) + (str.charAt(i + 1) - '0');
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0245, code lost:
    
        if (r4 != false) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Date A01(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i;
        int length = str.length();
        boolean z = false;
        if (length >= 7 && Character.isDigit(str.charAt(0)) && Character.isDigit(str.charAt(3)) && str.charAt(4) == '-' && Character.isDigit(str.charAt(5))) {
            z = true;
        }
        if (!z) {
            int i2 = length;
            while (true) {
                i2--;
                if (i2 < 0) {
                    if (str.charAt(0) != '-') {
                        String str3 = C83213tU.A00;
                        int length2 = str3.length();
                        boolean z2 = true;
                        if (length >= length2) {
                            if (length <= length2) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length2) {
                                        break;
                                    }
                                    int iCharAt = str.charAt(i3) - str3.charAt(i3);
                                    if (iCharAt == 0) {
                                        i3++;
                                    } else if (iCharAt >= 0) {
                                    }
                                }
                            }
                            z2 = false;
                        }
                    }
                    try {
                        return new Date(C83213tU.A06(str));
                    } catch (NumberFormatException unused) {
                        throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", str), parsePosition.getErrorIndex());
                    }
                }
                char cCharAt = str.charAt(i2);
                if (cCharAt < '0' || cCharAt > '9') {
                    if (i2 > 0 || cCharAt != '-') {
                        break;
                    }
                }
            }
            DateFormat simpleDateFormat = this.A00;
            if (simpleDateFormat == null) {
                DateFormat dateFormat = A04;
                TimeZone timeZone = this.A02;
                Locale locale = this._locale;
                Boolean bool = this._lenient;
                if (locale.equals(A06)) {
                    simpleDateFormat = (DateFormat) dateFormat.clone();
                    if (timeZone != null) {
                    }
                    if (bool != null) {
                        simpleDateFormat.setLenient(bool.booleanValue());
                    }
                    this.A00 = simpleDateFormat;
                } else {
                    simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
                    if (timeZone == null) {
                        timeZone = A07;
                    }
                }
                simpleDateFormat.setTimeZone(timeZone);
                if (bool != null) {
                }
                this.A00 = simpleDateFormat;
            }
            return simpleDateFormat.parse(str, parsePosition);
        }
        try {
            TimeZone timeZone2 = A07;
            if (this.A02 != null && 'Z' != str.charAt(length - 1)) {
                timeZone2 = this.A02;
            }
            Calendar calendar = this.A01;
            if (calendar == null) {
                calendar = (Calendar) A05.clone();
                this.A01 = calendar;
            }
            if (!calendar.getTimeZone().equals(timeZone2)) {
                calendar.setTimeZone(timeZone2);
            }
            calendar.setLenient(isLenient());
            calendar.clear();
            int iCharAt2 = 0;
            if (length <= 10) {
                if (!C18O.A1V(str, A09)) {
                    str2 = "yyyy-MM-dd";
                    throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", str, str2, this._lenient), 0);
                }
                calendar.set(((str.charAt(0) - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0'), A00(str, 5) - 1, A00(str, 8), 0, 0, 0);
                calendar.set(14, iCharAt2);
                return calendar.getTime();
            }
            Matcher matcher = A08.matcher(str);
            if (!matcher.matches()) {
                str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
                throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", str, str2, this._lenient), 0);
            }
            int iStart = matcher.start(2);
            int iEnd = matcher.end(2);
            int i4 = iEnd - iStart;
            if (i4 > 1) {
                int iA00 = A00(str, iStart + 1) * ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS;
                if (i4 >= 5) {
                    iA00 += A00(str, iEnd - 2) * 60;
                }
                char cCharAt2 = str.charAt(iStart);
                int i5 = iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                if (cCharAt2 == '-') {
                    i5 = iA00 * (-1000);
                }
                calendar.set(15, i5);
                calendar.set(16, 0);
            }
            calendar.set(((str.charAt(0) - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0'), A00(str, 5) - 1, A00(str, 8), A00(str, 11), A00(str, 14), (length <= 16 || str.charAt(16) != ':') ? 0 : A00(str, 17));
            int iStart2 = matcher.start(1) + 1;
            int iEnd2 = matcher.end(1);
            if (iStart2 < iEnd2 && (i = iEnd2 - iStart2) != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3 && i > 9) {
                            throw new ParseException(String.format("Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", str, matcher.group(1).substring(1)), iStart2);
                        }
                        iCharAt2 = 0 + (str.charAt(iStart2 + 2) - '0');
                    }
                    iCharAt2 += (str.charAt(iStart2 + 1) - '0') * 10;
                }
                iCharAt2 += (str.charAt(iStart2) - '0') * 100;
            }
            calendar.set(14, iCharAt2);
            return calendar.getTime();
        } catch (IllegalArgumentException e) {
            throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", str, e.getMessage()), parsePosition.getErrorIndex());
        }
    }

    public static void A02(StringBuffer stringBuffer, int i) {
        int i2 = i / 10;
        if (i2 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i2 + 48));
            i -= i2 * 10;
        }
        stringBuffer.append((char) (i + 48));
    }

    @Override // java.text.DateFormat, java.text.Format
    public /* bridge */ /* synthetic */ Object clone() {
        TimeZone timeZone = this.A02;
        return new C38281lB(this._lenient, this._locale, timeZone, this._tzSerializedWithColon);
    }

    @Override // java.text.DateFormat
    public boolean equals(Object obj) {
        return obj == this;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0102  */
    @Override // java.text.DateFormat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        int i;
        int offset;
        TimeZone timeZone = this.A02;
        if (timeZone == null) {
            timeZone = A07;
        }
        Calendar calendar = this.A01;
        if (calendar == null) {
            calendar = (Calendar) A05.clone();
            this.A01 = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        calendar.setTime(date);
        int i2 = calendar.get(1);
        if (calendar.get(0) == 0) {
            if (i2 == 1) {
                stringBuffer.append("+0000");
                stringBuffer.append('-');
                A02(stringBuffer, calendar.get(2) + 1);
                stringBuffer.append('-');
                A02(stringBuffer, calendar.get(5));
                stringBuffer.append('T');
                A02(stringBuffer, calendar.get(11));
                stringBuffer.append(':');
                A02(stringBuffer, calendar.get(12));
                stringBuffer.append(':');
                A02(stringBuffer, calendar.get(13));
                stringBuffer.append('.');
                int i3 = calendar.get(14);
                i = i3 / 100;
                if (i != 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append((char) (i + 48));
                    i3 -= i * 100;
                }
                A02(stringBuffer, i3);
                offset = timeZone.getOffset(calendar.getTimeInMillis());
                if (offset != 0) {
                    stringBuffer.append(this._tzSerializedWithColon ? "+00:00" : "+0000");
                    return stringBuffer;
                }
                int i4 = offset / 60000;
                int iAbs = Math.abs(i4 / 60);
                int iAbs2 = Math.abs(i4 % 60);
                stringBuffer.append(offset < 0 ? '-' : '+');
                A02(stringBuffer, iAbs);
                if (this._tzSerializedWithColon) {
                    stringBuffer.append(':');
                }
                A02(stringBuffer, iAbs2);
                return stringBuffer;
            }
            i2--;
            stringBuffer.append('-');
        } else if (i2 > 9999) {
            stringBuffer.append('+');
        }
        int i5 = i2 / 100;
        if (i5 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i5 > 99) {
                stringBuffer.append(i5);
            } else {
                A02(stringBuffer, i5);
            }
            i2 -= i5 * 100;
        }
        A02(stringBuffer, i2);
        stringBuffer.append('-');
        A02(stringBuffer, calendar.get(2) + 1);
        stringBuffer.append('-');
        A02(stringBuffer, calendar.get(5));
        stringBuffer.append('T');
        A02(stringBuffer, calendar.get(11));
        stringBuffer.append(':');
        A02(stringBuffer, calendar.get(12));
        stringBuffer.append(':');
        A02(stringBuffer, calendar.get(13));
        stringBuffer.append('.');
        int i32 = calendar.get(14);
        i = i32 / 100;
        if (i != 0) {
        }
        A02(stringBuffer, i32);
        offset = timeZone.getOffset(calendar.getTimeInMillis());
        if (offset != 0) {
        }
    }

    @Override // java.text.DateFormat
    public TimeZone getTimeZone() {
        return this.A02;
    }

    @Override // java.text.DateFormat
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // java.text.DateFormat
    public boolean isLenient() {
        Boolean bool = this._lenient;
        return bool == null || bool.booleanValue();
    }

    @Override // java.text.DateFormat
    public Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateA01 = A01(strTrim, parsePosition);
        if (dateA01 != null) {
            return dateA01;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (String str2 : A0A) {
            if (sbA0k.length() > 0) {
                sbA0k.append("\", \"");
            } else {
                sbA0k.append('\"');
            }
            sbA0k.append(str2);
        }
        sbA0k.append('\"');
        throw new ParseException(String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", strTrim, sbA0k.toString()), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public void setLenient(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean bool = this._lenient;
        if (boolValueOf != bool) {
            if (boolValueOf == null || !boolValueOf.equals(bool)) {
                this._lenient = boolValueOf;
                this.A00 = null;
            }
        }
    }

    @Override // java.text.DateFormat
    public void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.A02)) {
            return;
        }
        this.A00 = null;
        this.A02 = timeZone;
    }

    public String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", AnonymousClass001.A0Y(this), this.A02, this._locale, this._lenient);
    }

    public C38281lB() {
        this._tzSerializedWithColon = true;
        this._locale = A06;
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        try {
            return A01(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
