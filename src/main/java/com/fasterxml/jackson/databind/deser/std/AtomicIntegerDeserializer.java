package com.fasterxml.jackson.databind.deser.std;

import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC78133k5;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC39421nW;

/* loaded from: classes3.dex */
public class AtomicIntegerDeserializer extends StdScalarDeserializer {
    public static final long serialVersionUID = 1;

    public AtomicIntegerDeserializer() {
        super(AtomicInteger.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AtomicInteger A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        int iIntValue;
        if (abstractC78133k5.A1V()) {
            iIntValue = abstractC78133k5.A1f();
        } else {
            Integer numA0q = A0q(abstractC78133k5, c4mv, AtomicInteger.class);
            if (numA0q == null) {
                return null;
            }
            iIntValue = numA0q.intValue();
        }
        return new AtomicInteger(iIntValue);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return new AtomicInteger();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Integer;
    }
}
