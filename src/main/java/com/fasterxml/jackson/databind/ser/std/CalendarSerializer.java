package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.text.DateFormat;
import java.util.Calendar;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class CalendarSerializer extends DateTimeSerializerBase {
    public static final CalendarSerializer A00 = new CalendarSerializer(null, Calendar.class, null);

    public CalendarSerializer() {
        super(null, Calendar.class, null);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Calendar calendar = (Calendar) obj;
        if (A0L(abstractC90784Lo)) {
            c4mk.A0u(calendar == null ? 0L : calendar.getTimeInMillis());
        } else {
            A0K(c4mk, abstractC90784Lo, calendar.getTime());
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase
    public /* bridge */ /* synthetic */ DateTimeSerializerBase A0J(Boolean bool, DateFormat dateFormat) {
        return new CalendarSerializer(bool, Calendar.class, dateFormat);
    }
}
