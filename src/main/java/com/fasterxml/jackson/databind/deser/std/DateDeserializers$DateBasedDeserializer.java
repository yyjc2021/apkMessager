package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C38281lB;
import p000X.C38361lJ;
import p000X.C38801m1;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public abstract class DateDeserializers$DateBasedDeserializer extends StdScalarDeserializer implements InterfaceC882849j {
    public final DateFormat _customFormat;
    public final String _formatString;

    public DateDeserializers$DateBasedDeserializer(Class cls) {
        super(cls);
        this._customFormat = null;
        this._formatString = null;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.DateTime;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public Date A0x(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Date date;
        if (this._customFormat == null || !abstractC78133k5.A1b(EnumC39391nP.A0C)) {
            return super.A0x(abstractC78133k5, c4mv);
        }
        String strTrim = abstractC78133k5.A24().trim();
        if (strTrim.isEmpty()) {
            if (A0j(c4mv, strTrim).ordinal() != 3) {
                return null;
            }
            return new Date(0L);
        }
        synchronized (this._customFormat) {
            try {
                date = this._customFormat.parse(strTrim);
            } catch (ParseException unused) {
                c4mv.A0m(A0Y(), strTrim, "expected format \"%s\"", this._formatString);
                throw C0RU.createAndThrow();
            }
        }
        return date;
    }

    public DateDeserializers$DateBasedDeserializer A14(String str, DateFormat dateFormat) {
        if (this instanceof DateDeserializers$DateDeserializer) {
            return new DateDeserializers$DateDeserializer(this, str, dateFormat);
        }
        DateDeserializers$CalendarDeserializer dateDeserializers$CalendarDeserializer = (DateDeserializers$CalendarDeserializer) this;
        DateDeserializers$CalendarDeserializer dateDeserializers$CalendarDeserializer2 = new DateDeserializers$CalendarDeserializer(dateDeserializers$CalendarDeserializer, str, dateFormat);
        dateDeserializers$CalendarDeserializer2._defaultCtor = dateDeserializers$CalendarDeserializer._defaultCtor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dateDeserializers$CalendarDeserializer2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13, types: [X.1lB] */
    /* JADX WARN: Type inference failed for: r3v14, types: [X.1lB] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.text.DateFormat] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.text.DateFormat, java.text.SimpleDateFormat] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.text.DateFormat] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.fasterxml.jackson.databind.JsonDeserializer, com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer] */
    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        ?? c38281lB;
        Boolean bool;
        Class clsA0Y = A0Y();
        C38921mD c38921mD = c4mv._config;
        C38801m1 c38801m1AUW = interfaceC56093Rvi != null ? interfaceC56093Rvi.AUW(c38921mD, clsA0Y) : c38921mD.A00(clsA0Y);
        TimeZone timeZoneA02 = c38801m1AUW.A02();
        Boolean bool2 = c38801m1AUW._lenient;
        String strA0e = c38801m1AUW._pattern;
        if (strA0e != null && strA0e.length() > 0) {
            Locale locale = c38801m1AUW._locale;
            if (locale == null) {
                locale = c4mv._config._base._locale;
            }
            c38281lB = new SimpleDateFormat(strA0e, locale);
            if (timeZoneA02 == null && (timeZoneA02 = c4mv._config._base._timeZone) == null) {
                timeZoneA02 = C38361lJ.A00;
            }
            c38281lB.setTimeZone(timeZoneA02);
            if (bool2 != null) {
                c38281lB.setLenient(bool2.booleanValue());
            }
        } else if (timeZoneA02 != null) {
            C38361lJ c38361lJ = c4mv._config._base;
            DateFormat dateFormat = c38361lJ._dateFormat;
            if (dateFormat.getClass() == C38281lB.class) {
                Locale locale2 = c38801m1AUW._locale;
                if (locale2 == null) {
                    locale2 = c38361lJ._locale;
                }
                C38281lB c38281lB2 = (C38281lB) dateFormat;
                TimeZone timeZone = c38281lB2.A02;
                C38281lB c38281lB3 = c38281lB2;
                if (timeZoneA02 != timeZone) {
                    c38281lB3 = c38281lB2;
                    if (!timeZoneA02.equals(timeZone)) {
                        c38281lB3 = new C38281lB(c38281lB2._lenient, c38281lB2._locale, timeZoneA02, c38281lB2._tzSerializedWithColon);
                    }
                }
                boolean zEquals = locale2.equals(c38281lB3._locale);
                c38281lB = c38281lB3;
                if (!zEquals) {
                    c38281lB = new C38281lB(c38281lB3._lenient, locale2, c38281lB3.A02, c38281lB3._tzSerializedWithColon);
                }
                if (bool2 != null && bool2 != (bool = c38281lB._lenient) && !bool2.equals(bool)) {
                    c38281lB = new C38281lB(bool2, c38281lB._locale, c38281lB.A02, c38281lB._tzSerializedWithColon);
                }
            } else {
                c38281lB = (DateFormat) dateFormat.clone();
                c38281lB.setTimeZone(timeZoneA02);
                if (bool2 != null) {
                    c38281lB.setLenient(bool2.booleanValue());
                }
            }
            strA0e = this._formatString;
        } else {
            if (bool2 == null) {
                return this;
            }
            DateFormat dateFormat2 = c4mv._config._base._dateFormat;
            strA0e = this._formatString;
            if (dateFormat2.getClass() == C38281lB.class) {
                C38281lB c38281lB4 = (C38281lB) dateFormat2;
                Boolean bool3 = c38281lB4._lenient;
                C38281lB c38281lB5 = c38281lB4;
                if (bool2 != bool3) {
                    c38281lB5 = c38281lB4;
                    if (!bool2.equals(bool3)) {
                        c38281lB5 = new C38281lB(bool2, c38281lB4._locale, c38281lB4.A02, c38281lB4._tzSerializedWithColon);
                    }
                }
                StringBuilder sbA0l = AnonymousClass001.A0l(100);
                sbA0l.append("[one of: '");
                sbA0l.append("yyyy-MM-dd'T'HH:mm:ss.SSSX");
                sbA0l.append("', '");
                sbA0l.append("EEE, dd MMM yyyy HH:mm:ss zzz");
                sbA0l.append("' (");
                sbA0l.append(Boolean.FALSE.equals(c38281lB5._lenient) ? "strict" : "lenient");
                strA0e = AnonymousClass001.A0e(")]", sbA0l);
                c38281lB = c38281lB5;
            } else {
                DateFormat dateFormat3 = (DateFormat) dateFormat2.clone();
                dateFormat3.setLenient(bool2.booleanValue());
                boolean z = dateFormat3 instanceof SimpleDateFormat;
                c38281lB = dateFormat3;
                if (z) {
                    ((SimpleDateFormat) dateFormat3).toPattern();
                    c38281lB = dateFormat3;
                }
            }
            if (strA0e == null) {
                strA0e = "[unknown]";
            }
        }
        return A14(strA0e, c38281lB);
    }

    public DateDeserializers$DateBasedDeserializer(DateDeserializers$DateBasedDeserializer dateDeserializers$DateBasedDeserializer, String str, DateFormat dateFormat) {
        super(dateDeserializers$DateBasedDeserializer._valueClass);
        this._customFormat = dateFormat;
        this._formatString = str;
    }
}
