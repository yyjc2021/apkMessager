package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.sql.Date;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class SqlDateSerializer extends DateTimeSerializerBase {
    public SqlDateSerializer() {
        super(null, Date.class, null);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        java.util.Date date = (java.util.Date) obj;
        if (A0L(abstractC90784Lo)) {
            c4mk.A0u(date == null ? 0L : date.getTime());
        } else if (this._customFormat == null) {
            c4mk.A1A(date.toString());
        } else {
            A0K(c4mk, abstractC90784Lo, date);
        }
    }
}
