package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.android.accounts.p125v1.MapboxAccounts;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes10.dex */
public final class PR6 extends TypeAdapter {
    public static final InterfaceC55756Ro0 A01 = new C51279OpD(1);
    public final List A00;

    public PR6() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A00 = arrayListA0t;
        Locale locale = Locale.US;
        arrayListA0t.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayListA0t.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (QCI.A00 >= 9) {
            arrayListA0t.add(new SimpleDateFormat(AbstractC10760Rg.A0k("MMM d, yyyy", " ", "h:mm:ss a"), locale));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x010d A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01c3, ParseException -> 0x01fb, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01c3, blocks: (B:17:0x0035, B:19:0x0047, B:20:0x0049, B:22:0x0055, B:23:0x0057, B:25:0x0067, B:27:0x006d, B:31:0x008a, B:33:0x009a, B:34:0x009c, B:36:0x00a8, B:37:0x00aa, B:39:0x00b0, B:43:0x00ba, B:48:0x00ca, B:50:0x00d2, B:52:0x00d8, B:56:0x00e4, B:58:0x00e8, B:62:0x00f9, B:68:0x0107, B:70:0x010d, B:72:0x0114, B:73:0x0118, B:92:0x01b5, B:93:0x01c2, B:78:0x0151, B:80:0x015b, B:81:0x0161, B:83:0x016e, B:85:0x0176, B:87:0x018a, B:89:0x0198, B:90:0x01aa, B:91:0x01ae, B:63:0x00fc), top: B:112:0x0035, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ae A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01c3, ParseException -> 0x01fb, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01c3, blocks: (B:17:0x0035, B:19:0x0047, B:20:0x0049, B:22:0x0055, B:23:0x0057, B:25:0x0067, B:27:0x006d, B:31:0x008a, B:33:0x009a, B:34:0x009c, B:36:0x00a8, B:37:0x00aa, B:39:0x00b0, B:43:0x00ba, B:48:0x00ca, B:50:0x00d2, B:52:0x00d8, B:56:0x00e4, B:58:0x00e8, B:62:0x00f9, B:68:0x0107, B:70:0x010d, B:72:0x0114, B:73:0x0118, B:92:0x01b5, B:93:0x01c2, B:78:0x0151, B:80:0x015b, B:81:0x0161, B:83:0x016e, B:85:0x0176, B:87:0x018a, B:89:0x0198, B:90:0x01aa, B:91:0x01ae, B:63:0x00fc), top: B:112:0x0035, outer: #3 }] */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws C52131Pcf, ParseException {
        int iA00;
        int iA002;
        int iA003;
        int length;
        TimeZone timeZone;
        char cCharAt;
        if (jsonReader.A0K() == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        String strA0P = jsonReader.A0P();
        List list = this.A00;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    return ((DateFormat) it.next()).parse(strA0P);
                } catch (ParseException unused) {
                }
            }
            try {
                ParsePosition parsePosition = new ParsePosition(0);
                try {
                    int index = parsePosition.getIndex();
                    int i = index + 4;
                    int iA004 = AbstractC53826Qgp.A00(strA0P, index, i);
                    if (AbstractC53826Qgp.A01(strA0P, '-', i)) {
                        i++;
                    }
                    int i2 = i + 2;
                    int iA005 = AbstractC53826Qgp.A00(strA0P, i, i2);
                    if (AbstractC53826Qgp.A01(strA0P, '-', i2)) {
                        i2++;
                    }
                    int i3 = i2 + 2;
                    int iA006 = AbstractC53826Qgp.A00(strA0P, i2, i3);
                    boolean zA01 = AbstractC53826Qgp.A01(strA0P, 'T', i3);
                    int iA007 = 0;
                    if (!zA01 && strA0P.length() <= i3) {
                        GregorianCalendar gregorianCalendar = new GregorianCalendar(iA004, iA005 - 1, iA006);
                        gregorianCalendar.setLenient(false);
                        parsePosition.setIndex(i3);
                        return gregorianCalendar.getTime();
                    }
                    if (zA01) {
                        int i4 = i3 + 1;
                        int i5 = i4 + 2;
                        iA00 = AbstractC53826Qgp.A00(strA0P, i4, i5);
                        if (AbstractC53826Qgp.A01(strA0P, ':', i5)) {
                            i5++;
                        }
                        int i6 = i5 + 2;
                        iA007 = AbstractC53826Qgp.A00(strA0P, i5, i6);
                        if (AbstractC53826Qgp.A01(strA0P, ':', i6)) {
                            i6++;
                        }
                        int length2 = strA0P.length();
                        if (length2 > i6 && (cCharAt = strA0P.charAt(i6)) != 'Z' && cCharAt != '+' && cCharAt != '-') {
                            i3 = i6 + 2;
                            iA003 = AbstractC53826Qgp.A00(strA0P, i6, i3);
                            if (iA003 > 59 && iA003 < 63) {
                                iA003 = 59;
                            }
                            if (AbstractC53826Qgp.A01(strA0P, '.', i3)) {
                                int i7 = i3 + 1;
                                i3 = i7 + 1;
                                while (true) {
                                    if (i3 >= length2) {
                                        i3 = length2;
                                        break;
                                    }
                                    char cCharAt2 = strA0P.charAt(i3);
                                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                                        break;
                                    }
                                    i3++;
                                }
                                int iMin = Math.min(i3, i7 + 3);
                                iA002 = AbstractC53826Qgp.A00(strA0P, i7, iMin);
                                int i8 = iMin - i7;
                                if (i8 == 1) {
                                    iA002 *= 100;
                                } else if (i8 == 2) {
                                    iA002 *= 10;
                                }
                            } else {
                                iA002 = 0;
                            }
                            if (strA0P.length() > i3) {
                                throw AnonymousClass001.A0L("No time zone indicator");
                            }
                            char cCharAt3 = strA0P.charAt(i3);
                            if (cCharAt3 == 'Z') {
                                timeZone = AbstractC53826Qgp.A00;
                                length = i3 + 1;
                            } else {
                                if (cCharAt3 != '+' && cCharAt3 != '-') {
                                    throw new IndexOutOfBoundsException(AbstractC10760Rg.A0b("Invalid time zone indicator '", "'", cCharAt3));
                                }
                                String strSubstring = strA0P.substring(i3);
                                if (strSubstring.length() < 5) {
                                    strSubstring = AbstractC10760Rg.A0Z(strSubstring, MapboxAccounts.SKU_ID_MAPS_MAUS);
                                }
                                length = i3 + strSubstring.length();
                                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                                    timeZone = AbstractC53826Qgp.A00;
                                } else {
                                    String strA0Z = AbstractC10760Rg.A0Z("GMT", strSubstring);
                                    timeZone = TimeZone.getTimeZone(strA0Z);
                                    String id = timeZone.getID();
                                    if (!id.equals(strA0Z) && !id.replace(":", "").equals(strA0Z)) {
                                        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0x("Mismatching time zone indicator: ", strA0Z, " given, resolves to ", timeZone.getID()));
                                    }
                                }
                            }
                            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                            gregorianCalendar2.setLenient(false);
                            gregorianCalendar2.set(1, iA004);
                            gregorianCalendar2.set(2, iA005 - 1);
                            gregorianCalendar2.set(5, iA006);
                            gregorianCalendar2.set(11, iA00);
                            gregorianCalendar2.set(12, iA007);
                            gregorianCalendar2.set(13, iA003);
                            gregorianCalendar2.set(14, iA002);
                            parsePosition.setIndex(length);
                            return gregorianCalendar2.getTime();
                        }
                        iA002 = 0;
                        i3 = i6;
                    } else {
                        iA00 = 0;
                        iA002 = 0;
                    }
                    iA003 = 0;
                    if (strA0P.length() > i3) {
                    }
                } catch (IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException e) {
                    String strA0O = strA0P == null ? null : AbstractC10760Rg.A0O(strA0P, '\"', '\"');
                    String message = e.getMessage();
                    if (message == null || message.isEmpty()) {
                        message = AbstractC10760Rg.A0k("(", AnonymousClass001.A0Y(e), ")");
                    }
                    ParseException parseException = new ParseException(AbstractC10760Rg.A0x("Failed to parse date [", strA0O, "]: ", message), parsePosition.getIndex());
                    parseException.initCause(e);
                    throw parseException;
                }
            } catch (ParseException e2) {
                throw C55181Rc1.A00(jsonReader, strA0P, "' as Date; at path ", e2);
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            jsonWriter.A09();
            return;
        }
        List list = this.A00;
        DateFormat dateFormat = (DateFormat) C18N.A0p(list);
        synchronized (list) {
            str = dateFormat.format(date);
        }
        jsonWriter.A0G(str);
    }
}
