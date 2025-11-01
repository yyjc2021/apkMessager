package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.text.DateFormat;
import java.util.Date;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class DateSerializer extends DateTimeSerializerBase {
    public static final DateSerializer A00 = new DateSerializer(null, Date.class, null);

    public DateSerializer() {
        super(null, Date.class, null);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Date date = (Date) obj;
        if (A0L(abstractC90784Lo)) {
            c4mk.A0u(date == null ? 0L : date.getTime());
        } else {
            A0K(c4mk, abstractC90784Lo, date);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase
    public /* bridge */ /* synthetic */ DateTimeSerializerBase A0J(Boolean bool, DateFormat dateFormat) {
        return new DateSerializer(bool, Date.class, dateFormat);
    }
}
