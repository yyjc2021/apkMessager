package com.fasterxml.jackson.databind.deser.std;

import java.util.concurrent.atomic.AtomicLong;
import p000X.AbstractC78133k5;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC39421nW;

/* loaded from: classes2.dex */
public class AtomicLongDeserializer extends StdScalarDeserializer {
    public static final long serialVersionUID = 1;

    public AtomicLongDeserializer() {
        super(AtomicLong.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AtomicLong A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        long jIntValue;
        if (abstractC78133k5.A1V()) {
            jIntValue = abstractC78133k5.A1g();
        } else {
            Long lA0r = A0r(abstractC78133k5, c4mv, AtomicLong.class);
            if (lA0r == null) {
                return null;
            }
            jIntValue = lA0r.intValue();
        }
        return new AtomicLong(jIntValue);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return new AtomicLong();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Integer;
    }
}
