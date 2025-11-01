package com.fasterxml.jackson.databind.deser.std;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.util.Date;
import p000X.AbstractC78133k5;
import p000X.C4MV;

/* loaded from: classes10.dex */
public class DateDeserializers$TimestampDeserializer extends DateDeserializers$DateBasedDeserializer {
    public DateDeserializers$TimestampDeserializer() {
        super(Timestamp.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Timestamp A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Date dateA0x = A0x(abstractC78133k5, c4mv);
        if (dateA0x == null) {
            return null;
        }
        return new Timestamp(dateA0x.getTime());
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return new Timestamp(0L);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer
    public /* bridge */ /* synthetic */ DateDeserializers$DateBasedDeserializer A14(String str, DateFormat dateFormat) {
        return new DateDeserializers$TimestampDeserializer(this, str, dateFormat);
    }
}
