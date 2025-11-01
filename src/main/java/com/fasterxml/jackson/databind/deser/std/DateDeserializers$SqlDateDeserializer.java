package com.fasterxml.jackson.databind.deser.std;

import java.sql.Date;
import java.text.DateFormat;
import p000X.AbstractC78133k5;
import p000X.C4MV;

/* loaded from: classes10.dex */
public class DateDeserializers$SqlDateDeserializer extends DateDeserializers$DateBasedDeserializer {
    public DateDeserializers$SqlDateDeserializer() {
        super(Date.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Date A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        java.util.Date dateA0x = A0x(abstractC78133k5, c4mv);
        if (dateA0x == null) {
            return null;
        }
        return new Date(dateA0x.getTime());
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return new Date(0L);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer
    public /* bridge */ /* synthetic */ DateDeserializers$DateBasedDeserializer A14(String str, DateFormat dateFormat) {
        return new DateDeserializers$SqlDateDeserializer(this, str, dateFormat);
    }
}
