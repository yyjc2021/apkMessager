package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.lang.reflect.Constructor;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C38361lJ;
import p000X.C4MV;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class DateDeserializers$CalendarDeserializer extends DateDeserializers$DateBasedDeserializer {
    public Constructor _defaultCtor;

    public DateDeserializers$CalendarDeserializer() {
        super(Calendar.class);
        this._defaultCtor = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Calendar A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        Date dateA0x = A0x(abstractC78133k5, c4mv);
        Calendar calendar = null;
        if (dateA0x != null) {
            Constructor constructor = this._defaultCtor;
            if (constructor == null) {
                TimeZone timeZone = c4mv._config._base._timeZone;
                if (timeZone == null) {
                    timeZone = C38361lJ.A00;
                }
                Calendar calendar2 = Calendar.getInstance(timeZone);
                calendar2.setTime(dateA0x);
                return calendar2;
            }
            try {
                calendar = (Calendar) constructor.newInstance(null);
                calendar.setTimeInMillis(dateA0x.getTime());
                TimeZone timeZone2 = c4mv._config._base._timeZone;
                if (timeZone2 == null) {
                    timeZone2 = C38361lJ.A00;
                }
                if (timeZone2 != null) {
                    calendar.setTimeZone(timeZone2);
                    return calendar;
                }
            } catch (Exception e) {
                c4mv.A0o(A0Y(), e);
                throw C0RU.createAndThrow();
            }
        }
        return calendar;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(0L);
        return gregorianCalendar;
    }
}
