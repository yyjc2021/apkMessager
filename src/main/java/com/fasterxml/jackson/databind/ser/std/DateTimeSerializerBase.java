package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1GT;
import p000X.C38281lB;
import p000X.C38361lJ;
import p000X.C38791m0;
import p000X.C38801m1;
import p000X.C4MK;
import p000X.EnumC38811m2;
import p000X.EnumC38901mB;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;

/* loaded from: classes3.dex */
public abstract class DateTimeSerializerBase extends StdScalarSerializer implements InterfaceC55745Rnp {
    public final DateFormat _customFormat;
    public final AtomicReference _reusedCustomFormat;
    public final Boolean _useTimestamp;

    public DateTimeSerializerBase(Boolean bool, Class cls, DateFormat dateFormat) {
        super(cls);
        this._useTimestamp = bool;
        this._customFormat = dateFormat;
        this._reusedCustomFormat = dateFormat == null ? null : new AtomicReference();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return false;
    }

    public DateTimeSerializerBase A0J(Boolean bool, DateFormat dateFormat) {
        return new SqlDateSerializer(bool, Date.class, dateFormat);
    }

    public void A0K(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, java.util.Date date) {
        if (this._customFormat != null) {
            DateFormat dateFormat = (DateFormat) this._reusedCustomFormat.getAndSet(null);
            if (dateFormat == null) {
                dateFormat = (DateFormat) this._customFormat.clone();
            }
            c4mk.A1A(dateFormat.format(date));
            C1GT.A00(this._reusedCustomFormat, null, dateFormat);
            return;
        }
        EnumC38901mB enumC38901mB = EnumC38901mB.WRITE_DATES_AS_TIMESTAMPS;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        if (c38791m0.A0I(enumC38901mB)) {
            c4mk.A0u(date.getTime());
            return;
        }
        DateFormat dateFormat2 = abstractC90784Lo._dateFormat;
        if (dateFormat2 == null) {
            dateFormat2 = (DateFormat) c38791m0._base._dateFormat.clone();
            abstractC90784Lo._dateFormat = dateFormat2;
        }
        c4mk.A1A(dateFormat2.format(date));
    }

    public boolean A0L(AbstractC90784Lo abstractC90784Lo) {
        Boolean bool = this._useTimestamp;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this._customFormat != null) {
            return false;
        }
        if (abstractC90784Lo == null) {
            throw AbstractC10760Rg.A04("Null SerializerProvider passed for ", this._handledType.getName());
        }
        return abstractC90784Lo._config.A0I(EnumC38901mB.WRITE_DATES_AS_TIMESTAMPS);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00ab  */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        TimeZone timeZoneA02;
        String str;
        DateFormat c38281lB;
        DateFormat dateFormat;
        String str2;
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        if (c38801m1A02 == null) {
            return this;
        }
        EnumC38811m2 enumC38811m2 = c38801m1A02._shape;
        if (enumC38811m2.A00()) {
            return A0J(Boolean.TRUE, null);
        }
        String str3 = c38801m1A02._pattern;
        if (str3 == null || str3.length() <= 0) {
            Locale locale = c38801m1A02._locale;
            boolean zA1S = AnonymousClass001.A1S(locale);
            boolean z = (c38801m1A02.A00 == null && ((str = c38801m1A02._timezoneStr) == null || str.isEmpty())) ? false : true;
            boolean zA1W = C18O.A1W(enumC38811m2, EnumC38811m2.STRING);
            if (!zA1S && !z && !zA1W) {
                return this;
            }
            DateFormat dateFormat2 = abstractC90784Lo._config._base._dateFormat;
            if (dateFormat2 instanceof C38281lB) {
                C38281lB c38281lB2 = (C38281lB) dateFormat2;
                C38281lB c38281lB3 = c38281lB2;
                if (zA1S) {
                    boolean zEquals = locale.equals(c38281lB2._locale);
                    c38281lB3 = c38281lB2;
                    if (!zEquals) {
                        c38281lB3 = new C38281lB(c38281lB2._lenient, locale, c38281lB2.A02, c38281lB2._tzSerializedWithColon);
                    }
                }
                if (c38801m1A02.A00 == null) {
                    String str4 = c38801m1A02._timezoneStr;
                    c38281lB = c38281lB3;
                    if (str4 != null) {
                        c38281lB = c38281lB3;
                        if (!str4.isEmpty()) {
                            TimeZone timeZoneA022 = c38801m1A02.A02();
                            if (timeZoneA022 == null) {
                                timeZoneA022 = C38281lB.A07;
                            }
                            TimeZone timeZone = c38281lB3.A02;
                            c38281lB = c38281lB3;
                            if (timeZoneA022 != timeZone) {
                                c38281lB = c38281lB3;
                                if (!timeZoneA022.equals(timeZone)) {
                                    c38281lB = new C38281lB(c38281lB3._lenient, c38281lB3._locale, timeZoneA022, c38281lB3._tzSerializedWithColon);
                                }
                            }
                        }
                    }
                }
            } else {
                if (!(dateFormat2 instanceof SimpleDateFormat)) {
                    abstractC90784Lo.A0D(String.format("Configured `DateFormat` (%s) not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`", AnonymousClass001.A0Y(dateFormat2)), this._handledType);
                    throw C0RU.createAndThrow();
                }
                SimpleDateFormat simpleDateFormat = (SimpleDateFormat) dateFormat2;
                DateFormat simpleDateFormat2 = zA1S ? new SimpleDateFormat(simpleDateFormat.toPattern(), c38801m1A02._locale) : (DateFormat) simpleDateFormat.clone();
                timeZoneA02 = c38801m1A02.A02();
                c38281lB = simpleDateFormat2;
                if (timeZoneA02 != null) {
                    boolean zEquals2 = timeZoneA02.equals(simpleDateFormat2.getTimeZone());
                    dateFormat = simpleDateFormat2;
                    c38281lB = simpleDateFormat2;
                    if (!zEquals2) {
                    }
                }
            }
            return A0J(Boolean.FALSE, c38281lB);
        }
        Locale locale2 = c38801m1A02._locale;
        if (locale2 == null) {
            locale2 = abstractC90784Lo._config._base._locale;
        }
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(str3, locale2);
        if (c38801m1A02.A00 == null && ((str2 = c38801m1A02._timezoneStr) == null || str2.isEmpty())) {
            timeZoneA02 = abstractC90784Lo._config._base._timeZone;
            dateFormat = simpleDateFormat3;
            if (timeZoneA02 == null) {
                timeZoneA02 = C38361lJ.A00;
                dateFormat = simpleDateFormat3;
            }
        } else {
            timeZoneA02 = c38801m1A02.A02();
            dateFormat = simpleDateFormat3;
        }
        dateFormat.setTimeZone(timeZoneA02);
        c38281lB = dateFormat;
        return A0J(Boolean.FALSE, c38281lB);
    }
}
